package com.bytedance.android.livesdk.interactivity.publicscreen.widget;

import X.AbstractC1587520rIx;
import X.C0XNL;
import X.C1457470nvC;
import X.C1472090oIm;
import X.C1588480rKV;
import X.C1589050rLQ;
import X.C1589580rMH;
import X.C1589600rMJ;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FloatTextMessageView extends FrameLayout implements Observer<KVData> {
    public DataCenter a;
    public final boolean b;
    public final Function1<List<? extends AbstractC1587520rIx<?>>, Unit> c;
    public final C1589050rLQ d;
    public final SmoothLinearLayoutManager e;
    public Disposable f;
    public final Boolean g;
    public final int h;
    public final LimitedSizeHashMap<Long, Object> i;

    public final DataCenter getDataCenter() {
        return this.a;
    }

    private final C1588480rKV getStyle() {
        IRoom iRoomMiddlewareRoom = null;
        DataCenterMiddlewareExKt.isMiddlewareAnchor(this.a, false);
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        }
        C1588480rKV c1588480rKVLIZJ = C1589600rMJ.LIZJ(iRoomMiddlewareRoom);
        Intrinsics.checkNotNullExpressionValue(c1588480rKVLIZJ, "getPortraitShowStyle(...)");
        return c1588480rKVLIZJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ALogger.i("FloatTextMessageView", "onAttachedToWindow");
        if (this.g.booleanValue() || this.b) {
            DataCenter dataCenter = this.a;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_is_in_float_mode", Boolean.TRUE);
            }
            DataCenter dataCenter2 = this.a;
            C1589580rMH c1589580rMH = null;
            if (dataCenter2 != null) {
                c1589580rMH = (C1589580rMH) dataCenter2.get("data_room_text_message_presenter");
            }
            if ((c1589580rMH instanceof C1589580rMH) && c1589580rMH != null) {
                LIZ(c1589580rMH);
            }
            DataCenter dataCenter3 = this.a;
            if (dataCenter3 != null) {
                dataCenter3.observe("data_room_text_message_presenter", this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ALogger.i("FloatTextMessageView", "onDetachedFromWindow");
        super.onDetachedFromWindow();
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_is_in_float_mode", Boolean.FALSE);
        }
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
        if (this.g.booleanValue() || this.b) {
            this.i.clear();
        }
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1633140397 && key.equals("data_room_text_message_presenter")) {
                LIZ((C1589580rMH) kVData.getData());
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.w.FloatTextMessageView", "com_bytedance_android_livesdk_interactivity_publicscreen_widget_FloatTextMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C1589580rMH c1589580rMH) {
        C1589050rLQ c1589050rLQ;
        List<AbstractC1587520rIx<?>> list;
        Disposable disposableSubscribe;
        Observable<R> map;
        Observable observableObserveOn;
        C1589050rLQ c1589050rLQ2;
        List<AbstractC1587520rIx<?>> list2;
        int size;
        if (c1589580rMH != null && (c1589050rLQ = this.d) != null && (list = c1589050rLQ.a) != null) {
            list.clear();
            List<AbstractC1587520rIx<?>> list3 = c1589580rMH.d;
            Intrinsics.checkNotNull(list3);
            list.addAll(LIZIZ(list3));
            C1589050rLQ c1589050rLQ3 = this.d;
            if (c1589050rLQ3 != null) {
                c1589050rLQ3.notifyDataSetChanged();
            }
            SmoothLinearLayoutManager smoothLinearLayoutManager = this.e;
            if (smoothLinearLayoutManager != null && (c1589050rLQ2 = this.d) != null && (list2 = c1589050rLQ2.a) != null && (size = list2.size()) > 0) {
                smoothLinearLayoutManager.scrollToPosition(size - 1);
            }
            Disposable disposable = this.f;
            if (disposable != null) {
                disposable.dispose();
            }
            PublishSubject publishSubjectLJFF = c1589580rMH.LJFF();
            if (publishSubjectLJFF != null && (map = publishSubjectLJFF.map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 892), 42))) != 0 && (observableObserveOn = map.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 893), 391));
            } else {
                disposableSubscribe = null;
            }
            this.f = disposableSubscribe;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC1587520rIx<?>> LIZIZ(java.util.List<? extends X.AbstractC1587520rIx<?>> r9) {
        /*
            r8 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r7 = r9.iterator()
        L9:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r3 = r7.next()
            r2 = r3
            X.0rIx r2 = (X.AbstractC1587520rIx) r2
            com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap<java.lang.Long, java.lang.Object> r5 = r8.i
            long r0 = r2.LJIILLIIL()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r5.containsKey(r0)
            if (r0 != 0) goto L9
            com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap<java.lang.Long, java.lang.Object> r5 = r8.i
            long r0 = r2.LJIILLIIL()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            r0 = 0
            r5.put(r1, r0)
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r2.LIZIZ
            java.lang.String r5 = r0.getMessageMethod()
            java.lang.String r0 = "WebcastChatMessage"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            java.lang.String r0 = "WebcastGiftMessage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L7e
            java.lang.String r0 = "WebcastDoodleGiftMessage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L7e
            java.lang.String r0 = "GiftGroupMessage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L7e
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r1 = r2.LIZIZ
            java.lang.String r0 = "getMessage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = X.C1577560r2t.LIZ(r1)
            if (r0 != 0) goto L7e
            r2 = 0
        L66:
            java.lang.String r0 = "WebcastRoomMessage"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            java.lang.String r0 = "WebcastMemberMessage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r6 != 0) goto L7a
            if (r2 != 0) goto L7a
            if (r0 != 0) goto L7a
            if (r1 == 0) goto L9
        L7a:
            r4.add(r3)
            goto L9
        L7e:
            r2 = 1
            goto L66
        L80:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.widget.FloatTextMessageView.LIZIZ(java.util.List):java.util.List");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatTextMessageView(DataCenter dataCenter, Context context, boolean z, boolean z2, Function1 function1) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = dataCenter;
        this.b = z;
        this.c = function1;
        Boolean value = new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_FLOAT_WINDOW_LIFECYCLE_BUGFIX
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        this.g = value;
        int iLJFF = C1457470nvC.LIZ.getValue().LJFF();
        this.h = iLJFF;
        this.i = new LimitedSizeHashMap<>(iLJFF * 2);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d4122, this);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qtg);
        SmoothLinearLayoutManager smoothLinearLayoutManager = new SmoothLinearLayoutManager(context, 1);
        this.e = smoothLinearLayoutManager;
        C1589050rLQ c1589050rLQ = new C1589050rLQ(context, new ArrayList(), z2);
        this.d = c1589050rLQ;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(smoothLinearLayoutManager);
            recyclerView.setAdapter(c1589050rLQ);
            recyclerView.addItemDecoration(new C1472090oIm(1, (int) UIUtils.dip2Px(context, 3.0f), false));
        }
        if (!value.booleanValue() && !z) {
            DataCenter dataCenter2 = this.a;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_is_in_float_mode", Boolean.TRUE);
            }
            DataCenter dataCenter3 = this.a;
            C1589580rMH c1589580rMH = dataCenter3 != null ? (C1589580rMH) dataCenter3.get("data_room_text_message_presenter") : null;
            if ((c1589580rMH instanceof C1589580rMH) && c1589580rMH != null) {
                LIZ(c1589580rMH);
            }
            DataCenter dataCenter4 = this.a;
            if (dataCenter4 != null) {
                dataCenter4.observe("data_room_text_message_presenter", this);
            }
        }
    }
}
