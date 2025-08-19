package X;

import Y.ACallableS419S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.graphics.PointF;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.event.WannaSendGiftEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.17R4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17R4 implements C07VH, C17R5 {
    public final InterfaceC1605870rmY a;
    public final InterfaceC1640640sgd b;
    public final InterfaceC1642330sjM c;
    public final InterfaceC1650790sx0 d;
    public C17R3 e;
    public final CompositeDisposable f;
    public boolean g;

    @Override // X.C17R5
    public final C17R3 JM() {
        C17R3 c17r3 = new C17R3();
        this.e = c17r3;
        return c17r3;
    }

    @Override // X.C17R5
    public final Single<Map<String, String>> Ib0() {
        Single<Map<String, String>> singleDefer = Single.defer(new ACallableS419S0100000_32(this, 0));
        Intrinsics.checkNotNullExpressionValue(singleDefer, "defer(...)");
        return singleDefer;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.clear();
        this.e = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // X.C07VH
    public final void onStart() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.C17R5
    public final View tf0() {
        C17MI c17mi;
        C17MI c17mi2;
        View viewMd;
        C17R3 c17r3 = this.e;
        if (c17r3 != null) {
            GoldCoinEntranceWidget goldCoinEntranceWidget = c17r3.a;
            if (goldCoinEntranceWidget != null && (c17mi2 = goldCoinEntranceWidget.e) != null && (viewMd = c17mi2.Md()) != null) {
                return viewMd;
            }
            GoldCoinEntranceWidgetNew goldCoinEntranceWidgetNew = c17r3.b;
            if (goldCoinEntranceWidgetNew != null && goldCoinEntranceWidgetNew.c != null && (c17mi = goldCoinEntranceWidgetNew.e) != null) {
                return c17mi.Md();
            }
        }
        return null;
    }

    public final void LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("key", "giftPanel");
        if (this.c.LJJJJZI()) {
            jSONObject2.put("height", Float.valueOf(C1621630sBy.LJJIJ(0)));
        } else {
            jSONObject2.put("width", 398);
        }
        jSONObject.put("data", jSONObject2);
        if (((C07C1) C1646510sq6.LIZIZ.getValue(null, C1646510sq6.LIZ[0])).LJIILIIL() || this.c.LJJJJZI()) {
            ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("webcast.commonbox.move.panel_open", jSONObject);
            ALogger.d("GoldBoxService", "notify gold box to move");
            this.g = false;
        }
        if (this.e != null && C17R6.LIZ().LIZ()) {
            yX0("right");
        }
    }

    @Override // X.C17R5
    public final void ge0(boolean z) {
        C17R3 c17r3 = this.e;
        if (c17r3 != null) {
            c17r3.Jg(z);
        }
    }

    public final void onEvent(WannaSendGiftEvent wannaSendGiftEvent) throws JSONException {
        if (this.g) {
            LIZ();
        }
    }

    @Override // X.C17R5
    public final void yX0(String postion) throws JSONException {
        Intrinsics.checkNotNullParameter(postion, "postion");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("position", postion);
        jSONObject.put("data", jSONObject2);
        ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("pendant_position_update_event", jSONObject2);
        ALogger.d("GoldBoxService", "notify gold box to move");
    }

    @Override // X.C17R5
    public final void c20(float f, float f2) {
        int width;
        int height;
        C17R3 c17r3 = this.e;
        if (c17r3 != null) {
            GoldCoinEntranceWidget goldCoinEntranceWidget = c17r3.a;
            int i = 0;
            if (goldCoinEntranceWidget != null && goldCoinEntranceWidget.c != null) {
                goldCoinEntranceWidget.Ig();
                ViewOnTouchListenerC1131350fRC viewOnTouchListenerC1131350fRC = goldCoinEntranceWidget.c;
                if (viewOnTouchListenerC1131350fRC != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewOnTouchListenerC1131350fRC, new int[2]);
                    PointF pointF = new PointF();
                    pointF.x = r6[0] + (viewOnTouchListenerC1131350fRC.getWidth() / 2);
                    pointF.y = r6[1] + (viewOnTouchListenerC1131350fRC.getHeight() / 2);
                    ArrayList arrayList = (ArrayList) goldCoinEntranceWidget.h;
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            final ImageView imageView = (ImageView) next;
                            imageView.setX(pointF.x - (GoldCoinEntranceWidget.k / 2));
                            imageView.setY((pointF.y - GoldCoinEntranceWidget.l) - C1621630sBy.LJIIL());
                            AnimatorSet animatorSetLIZ = C965803jJ.LIZ(imageView, imageView.getX(), imageView.getY(), f, f2 - (r1 / 2), i2);
                            TimonTransmit.android_animation_Animator_addListener(animatorSetLIZ, new Animator.AnimatorListener() { // from class: X.03fN
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator p0) {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator p0) {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    imageView.setVisibility(0);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator p0) {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    imageView.setVisibility(8);
                                    imageView.setAlpha(0.0f);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator p0) {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    imageView.setVisibility(8);
                                    imageView.setAlpha(0.0f);
                                }
                            });
                            animatorSetLIZ.start();
                            ((ArrayList) goldCoinEntranceWidget.i).add(animatorSetLIZ);
                            i2 = i3;
                        }
                    }
                }
            }
            GoldCoinEntranceWidgetNew goldCoinEntranceWidgetNew = c17r3.b;
            if (goldCoinEntranceWidgetNew != null && goldCoinEntranceWidgetNew.c != null) {
                goldCoinEntranceWidgetNew.Ig();
                ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ = goldCoinEntranceWidgetNew.c;
                if (viewOnTouchListenerC1147700frZ != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewOnTouchListenerC1147700frZ, iArr);
                    PointF pointF2 = new PointF();
                    int i4 = iArr[0];
                    ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ2 = goldCoinEntranceWidgetNew.c;
                    if (viewOnTouchListenerC1147700frZ2 != null) {
                        width = viewOnTouchListenerC1147700frZ2.getWidth();
                    } else {
                        width = 0;
                    }
                    pointF2.x = i4 + (width / 2);
                    int i5 = iArr[1];
                    ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ3 = goldCoinEntranceWidgetNew.c;
                    if (viewOnTouchListenerC1147700frZ3 != null) {
                        height = viewOnTouchListenerC1147700frZ3.getHeight();
                    } else {
                        height = 0;
                    }
                    pointF2.y = i5 + (height / 2);
                    ArrayList arrayList2 = (ArrayList) goldCoinEntranceWidgetNew.h;
                    if (true ^ arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (true) {
                            int i6 = i;
                            if (it2.hasNext()) {
                                Object next2 = it2.next();
                                i++;
                                if (i6 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                final ImageView imageView2 = (ImageView) next2;
                                imageView2.setX(pointF2.x - (GoldCoinEntranceWidgetNew.o / 2));
                                imageView2.setY((pointF2.y - GoldCoinEntranceWidgetNew.p) - C1621630sBy.LJIIL());
                                AnimatorSet animatorSetLIZ2 = C965803jJ.LIZ(imageView2, imageView2.getX(), imageView2.getY(), f, f2 - (r1 / 2), i6);
                                TimonTransmit.android_animation_Animator_addListener(animatorSetLIZ2, new Animator.AnimatorListener() { // from class: X.03fO
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        imageView2.setVisibility(0);
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        imageView2.setVisibility(8);
                                        imageView2.setAlpha(0.0f);
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        imageView2.setVisibility(8);
                                        imageView2.setAlpha(0.0f);
                                    }
                                });
                                animatorSetLIZ2.start();
                                ((ArrayList) goldCoinEntranceWidgetNew.i).add(animatorSetLIZ2);
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public C17R4(InterfaceC1605870rmY inst, InterfaceC1640640sgd vsService, InterfaceC1642330sjM roomDataService, InterfaceC1650790sx0 giftDynamicPanelLynxBehaviorService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(vsService, "vsService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(giftDynamicPanelLynxBehaviorService, "giftDynamicPanelLynxBehaviorService");
        this.a = inst;
        this.b = vsService;
        this.c = roomDataService;
        this.d = giftDynamicPanelLynxBehaviorService;
        this.f = new CompositeDisposable();
    }
}
