package com.bytedance.android.live.liveinteract.hamlet;

import X.C0PN5;
import X.C0PSK;
import X.C0PSL;
import X.C0PSM;
import X.C0Q26;
import X.C0XNL;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C645310PCs;
import X.C647990PNa;
import X.C648110PNm;
import X.C668340Q3h;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702406ep;
import X.InterfaceC314510CEk;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class HamletInterceptTouchFrameLayout extends FrameLayout {
    public long a;
    public final List<C0PSM> b;
    public final CompositeDisposable c;
    public DataCenter d;
    public final Paint e;
    public final Paint f;
    public final boolean g;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.dispose();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33ff0000"));
        this.e.setStyle(Paint.Style.FILL);
        this.f.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(UnitExtKt.LIZIZ(2));
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.d = dataCenter;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (this.g) {
            Iterator<C0PSM> it = this.b.iterator();
            while (it.hasNext()) {
                RectF rectF = it.next().LIZIZ;
                if (rectF != null) {
                    canvas.drawRect(rectF, this.e);
                    canvas.drawRect(rectF, this.f);
                }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.HamletInterceptTouchFrameLayout", "com_bytedance_android_live_liveinteract_hamlet_HamletInterceptTouchFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        List list;
        int iLLLIIIL;
        Object next;
        List<C0PSK> listLIZIZ;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value;
        if (motionEvent == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        ((ArrayList) this.b).clear();
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c0pn5LIZ.A.LIZ(c0pn5LIZ, C0PN5.H[19])) != null && (list = (List) interfaceC1162304Zu.getValue()) != null) {
            C0PN5 c0pn5LIZ2 = C645310PCs.LIZ();
            if (c0pn5LIZ2 != null && (interfaceC1702406epEl1 = c0pn5LIZ2.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null) {
                iLLLIIIL = value.LLLIIIL();
            } else {
                iLLLIIIL = -1;
            }
            try {
                ALogger.e("HamletAvatar", "TouchAvatar, updateRectList, currentCameraIndex=" + iLLLIIIL + ", sei=" + GsonHelper.get().toJson(list));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.HamletInterceptTouchFrameLayout", "updateRectList", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (iLLLIIIL >= 0 && iLLLIIIL < list.size()) {
                Iterator it = list.iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                } while (((C0PSL) next).LIZ() != iLLLIIIL);
                C0PSL c0psl = (C0PSL) next;
                if (c0psl != null && (listLIZIZ = c0psl.LIZIZ()) != null) {
                    for (C0PSK c0psk : listLIZIZ) {
                        RectF rectF = new RectF();
                        rectF.left = getWidth() * c0psk.LIZLLL();
                        rectF.top = getHeight() * c0psk.LJ();
                        rectF.right = rectF.left + (getWidth() * c0psk.LIZJ());
                        rectF.bottom = rectF.top + (getHeight() * c0psk.LIZ());
                        C0PSM c0psm = new C0PSM();
                        c0psm.LIZIZ = rectF;
                        c0psm.LIZ = c0psk.LIZIZ();
                        ((ArrayList) this.b).add(c0psm);
                    }
                }
            }
        }
        Integer numValueOf = Integer.valueOf(motionEvent.getAction());
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                if (this.a == 0 || System.currentTimeMillis() - this.a > 300) {
                    Iterator it2 = ((ArrayList) this.b).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        C0PSM c0psm2 = (C0PSM) it2.next();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        RectF rectF2 = c0psm2.LIZIZ;
                        if (rectF2 != null && rectF2.contains(x, y)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("TouchAvatar, responseAvatarTouchIfNeed, ex=");
                            sb.append(motionEvent.getX());
                            sb.append(", ey=");
                            sb.append(motionEvent.getY());
                            sb.append(", uid=");
                            sb.append(c0psm2.LIZ);
                            sb.append(", Rect=");
                            sb.append(c0psm2.LIZIZ);
                            ALogger.e("HamletAvatar", StringBuilderCache.release(sb));
                            DataCenter dataCenter = this.d;
                            if (dataCenter != null) {
                                dataCenter.lambda$put$1("data_hamlet_avatar_layout_animate", c0psm2.LIZ);
                            }
                            boolean z = C668340Q3h.LIZ;
                            Integer numLJI = C309430Bxq.LJI();
                            IRoom value2 = null;
                            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                            if (room != null) {
                                value2 = room.getValue();
                            }
                            if (C668340Q3h.LJIIIIZZ(numLJI, 0, value2)) {
                                String str = c0psm2.LIZ;
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("type", "click");
                                jsonObject.addProperty("userID", str);
                                InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
                                if (interfaceC314510CEkDynamicService != null) {
                                    interfaceC314510CEkDynamicService.X3("avatar", jsonObject, "avatar_event", false);
                                }
                            }
                        }
                    }
                    this.a = System.currentTimeMillis();
                }
            } else {
                numValueOf.intValue();
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HamletInterceptTouchFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList();
        this.c = new CompositeDisposable();
        this.e = new Paint();
        this.f = new Paint();
        boolean z = C648110PNm.LIZ;
        boolean zLIZLLL = C647990PNa.LIZ.getValue().LIZLLL();
        this.g = zLIZLLL;
        if (zLIZLLL) {
            setWillNotDraw(false);
        }
    }
}
