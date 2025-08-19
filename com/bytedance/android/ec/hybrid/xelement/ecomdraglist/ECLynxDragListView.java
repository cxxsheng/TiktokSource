package com.bytedance.android.ec.hybrid.xelement.ecomdraglist;

import X.C1EVG;
import X.C1EVH;
import X.C1EVI;
import X.C1EVK;
import X.C326590CkQ;
import android.os.Looper;
import android.os.Message;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil;
import com.bytedance.android.ec.hybrid.xelement.ecomdraglist.ECLynxDragListView;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ECLynxDragListView extends UIList {
    public static final C1EVK Companion = new Object() { // from class: X.1EVK
    };
    public DragDirection dragDirection;
    public boolean dragEnable;
    public C1EVI dragHelper;
    public int dragSlideSpeed;
    public int dragTriggerDuration;
    public final C1EVH handler;
    public ItemTouchHelper itemTouchHelper;
    public final C1EVG itemTouchListener;
    public boolean needUpdateDragEnable;
    public boolean needVibrate;
    public JavaOnlyArray stoneIndexes;

    private final void updateEnableDrag() {
        if (this.dragEnable) {
            C1EVI c1evi = new C1EVI(this);
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(c1evi);
            itemTouchHelper.attachToRecyclerView(getRecyclerView());
            getRecyclerView().addOnItemTouchListener(this.itemTouchListener);
            this.dragHelper = c1evi;
            this.itemTouchHelper = itemTouchHelper;
            return;
        }
        this.dragHelper = null;
        ItemTouchHelper itemTouchHelper2 = this.itemTouchHelper;
        if (itemTouchHelper2 != null) {
            itemTouchHelper2.attachToRecyclerView(null);
        }
        getRecyclerView().removeOnItemTouchListener(this.itemTouchListener);
        this.itemTouchHelper = null;
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        if (C326590CkQ.LIZ() && this.needUpdateDragEnable) {
            updateEnableDrag();
            this.needUpdateDragEnable = false;
        }
        C1EVI c1evi = this.dragHelper;
        if (c1evi != null && c1evi.LJ != null) {
            setNoInvalidate(true);
        }
        super.onPropsUpdated();
        JavaOnlyMap platformInfo = getPlatformInfo();
        Intrinsics.checkNotNullExpressionValue(platformInfo, "getPlatformInfo(...)");
        ReadableMap map = platformInfo.getMap("diffResult");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom-draggable-list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxDragListView, ===============");
        sb.append(GsonProtectorUtils.toJson(ECHybridGsonUtil.INSTANCE.getGson(), map));
        eCLoggerTag.i(StringBuilderCache.release(sb));
        C1EVI c1evi2 = this.dragHelper;
        if (c1evi2 != null) {
            c1evi2.LIZ();
        }
    }

    @LynxProp(defaultInt = 100, name = "drag-trigger-duration")
    public final void setDragTriggerDuration(int i) {
        if (this.dragTriggerDuration != i) {
            this.dragTriggerDuration = i;
        }
    }

    @LynxProp(name = "need-vibrate")
    public final void setNeedVibrate(boolean z) {
        if (z != this.needVibrate) {
            this.needVibrate = z;
        }
    }

    @LynxProp(defaultBoolean = false, name = "drag-enable")
    public final void setDragEnable(boolean z) {
        if (this.dragEnable != z) {
            this.dragEnable = z;
            if (C326590CkQ.LIZ()) {
                this.needUpdateDragEnable = true;
            } else {
                updateEnableDrag();
            }
        }
    }

    @LynxProp(defaultInt = -1, name = "drag-slide-speed")
    public final void setDragSlideSpeed(int i) {
        int dp = -1;
        if (i != -1) {
            dp = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(i));
        }
        if (this.dragSlideSpeed != dp) {
            this.dragSlideSpeed = dp;
        }
    }

    @LynxProp(name = "stone-indexes")
    public final void setStoneIndexes(ReadableArray stoneIndexes) {
        Intrinsics.checkNotNullParameter(stoneIndexes, "stoneIndexes");
        if ((stoneIndexes instanceof JavaOnlyArray) && !Intrinsics.areEqual(this.stoneIndexes, stoneIndexes)) {
            this.stoneIndexes = (JavaOnlyArray) stoneIndexes;
        }
    }

    public final void vibrate(long j) {
        Vibrator vibrator;
        Object systemService = getLynxContext().getSystemService("vibrator");
        if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
            vibrator.vibrate(j);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EVG] */
    public ECLynxDragListView(LynxContext lynxContext) {
        super(lynxContext);
        this.dragTriggerDuration = 100;
        this.dragSlideSpeed = -1;
        this.stoneIndexes = new JavaOnlyArray();
        this.dragDirection = DragDirection.DIRECTION_ALL;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1EVH
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 0) {
                        ECLynxDragListView eCLynxDragListView = this.r;
                        if (eCLynxDragListView.needVibrate) {
                            eCLynxDragListView.vibrate(200L);
                        }
                        ItemTouchHelper itemTouchHelper = this.r.itemTouchHelper;
                        if (itemTouchHelper != null) {
                            Object obj = msg.obj;
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
                            itemTouchHelper.startDrag((RecyclerView.ViewHolder) obj);
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ECLynxDragListView_<init>_handler");
        this.handler = (C1EVH) transmitHandler;
        this.itemTouchListener = new RecyclerView.OnItemTouchListener() { // from class: X.1EVG
            public final int a;
            public float b;
            public float c;
            public boolean d;

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
                if (z) {
                    QmiHandler.removeMessages2(this.e.handler, 0);
                }
            }

            {
                this.a = ViewConfiguration.get(this.e.getRecyclerView().getContext()).getScaledTouchSlop();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                float x = e.getX();
                float y = e.getY();
                if (e.getAction() == 0) {
                    this.b = x;
                    this.c = y;
                    this.d = false;
                    View viewFindChildViewUnder = rv.findChildViewUnder(x, y);
                    if (viewFindChildViewUnder != null) {
                        RecyclerView.ViewHolder childViewHolder = rv.getChildViewHolder(viewFindChildViewUnder);
                        Intrinsics.checkNotNullExpressionValue(childViewHolder, "getChildViewHolder(...)");
                        if (this.e.stoneIndexes.isEmpty() || !this.e.stoneIndexes.contains(Long.valueOf(childViewHolder.getAdapterPosition()))) {
                            Message messageObtainMessage = obtainMessage(0);
                            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                            messageObtainMessage.obj = childViewHolder;
                            sendMessageDelayed(messageObtainMessage, r0.dragTriggerDuration);
                        }
                    }
                } else if (e.getAction() != 1 && e.getAction() != 3) {
                    if (e.getAction() == 2 && !this.d && QmiHandler.hasMessages2(this.e.handler, 0) && (Math.abs(x - this.b) > this.a || Math.abs(y - this.c) > this.a)) {
                        this.d = true;
                        QmiHandler.removeMessages2(this.e.handler, 0);
                        return false;
                    }
                } else if (QmiHandler.hasMessages2(this.e.handler, 0)) {
                    QmiHandler.removeMessages2(this.e.handler, 0);
                    return false;
                }
                return false;
            }
        };
    }

    @LynxProp(name = "drag-direction")
    public final void setDragDirection(int i) {
        if (i == this.dragDirection.getDirection()) {
            return;
        }
        DragDirection dragDirection = DragDirection.DIRECTION_HORIZONTAL;
        if (i == dragDirection.getDirection()) {
            this.dragDirection = dragDirection;
            return;
        }
        DragDirection dragDirection2 = DragDirection.DIRECTION_VERTICAL;
        if (i == dragDirection2.getDirection()) {
            this.dragDirection = dragDirection2;
        } else {
            this.dragDirection = DragDirection.DIRECTION_ALL;
        }
    }

    public final void sendDragMoveEvent(int i, int i2) {
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "dragmove");
        lynxDetailEvent.addDetail("position", Integer.valueOf(i));
        lynxDetailEvent.addDetail("targetPosition", Integer.valueOf(i2));
        getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
    }

    public final void sendDragStateChangeEvent(String state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "dragstatechange");
        lynxDetailEvent.addDetail("state", state);
        lynxDetailEvent.addDetail("position", Integer.valueOf(i));
        getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
    }
}
