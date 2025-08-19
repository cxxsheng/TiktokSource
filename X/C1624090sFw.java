package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0sFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624090sFw {
    public final InterfaceC1623710sFK LIZ;
    public final List<String> LIZIZ;
    public final CardConstraint LIZJ;

    public static ViewGroup LIZ(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.android.live.messagewindow.business.util.CardContentHelper.buildCardContainer()");
        return frameLayout;
    }

    public static ViewGroup LIZIZ(AbstractC1625090sHY abstractC1625090sHY) {
        ViewGroup viewGroup;
        View view = abstractC1625090sHY.h;
        if (!(view instanceof ViewGroup) || (viewGroup = (ViewGroup) view) == null || viewGroup.getTag(R.id._1gf_res_0x7f0ab2c3) == null) {
            return null;
        }
        return viewGroup;
    }

    public C1624090sFw(InterfaceC1623710sFK callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{CardTypeAndPriority.DrawAndGuess.getType(), CardTypeAndPriority.WatchVideo.getType(), CardTypeAndPriority.AudienceLink.getType(), CardTypeAndPriority.VideoTalk.getType()});
        this.LIZJ = new CardConstraint(-2, -2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#88008800");
    }

    public static void LIZJ(View cardContainer, CardConstraint constraint) {
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        ViewGroup.LayoutParams layoutParams2 = cardContainer.getLayoutParams();
        if (!(layoutParams2 instanceof ConstraintLayout.LayoutParams) || (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new ConstraintLayout.LayoutParams(constraint.LIZ, constraint.LIZIZ);
        }
        if (!(constraint instanceof CardConstraint)) {
            constraint = new CardConstraint(constraint);
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = constraint.LIZLLL;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = constraint.LJ;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = constraint.LJFF;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = constraint.LJI;
        ((ViewGroup.MarginLayoutParams) layoutParams).width = constraint.LIZ;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = constraint.LIZIZ;
        int i = C1624100sFx.LIZ[constraint.LIZJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    layoutParams.bottomToBottom = 0;
                    layoutParams.rightToRight = 0;
                    layoutParams.topToTop = -1;
                } else {
                    layoutParams.topToTop = 0;
                    layoutParams.rightToRight = 0;
                    layoutParams.bottomToBottom = 0;
                }
            } else {
                layoutParams.topToTop = 0;
                layoutParams.rightToRight = 0;
                layoutParams.bottomToBottom = -1;
            }
        } else {
            layoutParams.topToTop = 0;
            layoutParams.leftToLeft = 0;
            layoutParams.bottomToBottom = -1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardContainer, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0lMD] */
    public final void LIZLLL(final Context context, final ViewGroup rootView, AbstractC1625090sHY window, Function3<? super AbstractC1625090sHY, ? super ViewGroup, ? super WidgetElement, Unit> onLoaded) throws Throwable {
        final ViewGroup viewGroupLIZIZ;
        boolean z;
        int iLJIIIIZZ;
        float fLLLFF;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJm1;
        Widget widget;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(onLoaded, "onLoaded");
        InterfaceC1624110sFy<?, ?> interfaceC1624110sFyContent = window.content();
        WidgetElement widgetElementLIZ = null;
        if (interfaceC1624110sFyContent instanceof InterfaceC1358980lML) {
            viewGroupLIZIZ = LIZIZ(window);
            if (viewGroupLIZIZ == null) {
                viewGroupLIZIZ = LIZ(context);
                View view = (View) interfaceC1624110sFyContent.LIZ(new Object(context, viewGroupLIZIZ) { // from class: X.0lMI
                    public final Context LIZ;
                    public final ViewGroup LIZIZ;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, this.LIZIZ};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C1358950lMI) {
                            return CheckNpe.checkEqual(((C1358950lMI) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("IViewContent$Params:%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(viewGroupLIZIZ, "parent");
                        this.LIZ = context;
                        this.LIZIZ = viewGroupLIZIZ;
                    }
                });
                ViewParent parent = view.getParent();
                if (parent != null && (!Intrinsics.areEqual(parent, viewGroupLIZIZ)) && (parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                    viewGroup2.clearAnimation();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                    viewGroupLIZIZ.addView(view);
                } else {
                    viewGroupLIZIZ.addView(view);
                }
            }
        } else {
            if (interfaceC1624110sFyContent instanceof InterfaceC1358990lMM) {
                int iIntValue = ((Number) interfaceC1624110sFyContent.LIZ(Unit.INSTANCE)).intValue();
                if (iIntValue > 0) {
                    viewGroupLIZIZ = LIZIZ(window);
                    if (viewGroupLIZIZ == null) {
                        viewGroupLIZIZ = LIZ(context);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), iIntValue, viewGroupLIZIZ, true);
                    }
                }
                viewGroupLIZIZ = null;
            } else if (interfaceC1624110sFyContent instanceof InterfaceC1360680lP5) {
                InterfaceC1360680lP5 interfaceC1360680lP5 = (InterfaceC1360680lP5) interfaceC1624110sFyContent;
                Class cls = (Class) interfaceC1360680lP5.LIZ(Unit.INSTANCE);
                viewGroupLIZIZ = LIZIZ(window);
                if (viewGroupLIZIZ == null && (viewGroupLIZIZ = interfaceC1360680lP5.LIZIZ(new Object(context, rootView) { // from class: X.0lMD
                    public final Context LIZ;
                    public final ViewGroup LIZIZ;

                    public final Object[] LIZ() {
                        return new Object[]{this.LIZ, this.LIZIZ};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C1358900lMD) {
                            return CheckNpe.checkEqual(((C1358900lMD) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("IWidgetClassContent$Params:%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(rootView, "parent");
                        this.LIZ = context;
                        this.LIZIZ = rootView;
                    }
                })) == null) {
                    viewGroupLIZIZ = LIZ(context);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(viewGroupLIZIZ);
                widgetElementLIZ = this.LIZ.LIZ(viewGroupLIZIZ, cls, false, false, null);
                if (widgetElementLIZ != null && (widget = (Widget) widgetElementLIZ.LJFF(cls)) != null) {
                    interfaceC1360680lP5.LIZJ(widget);
                }
            } else {
                if ((interfaceC1624110sFyContent instanceof C1624200sG7) && C07YC.LJ()) {
                    viewGroupLIZIZ = LIZIZ(window);
                    if (viewGroupLIZIZ == null) {
                        if (Intrinsics.areEqual(this.LIZJ, window.LJJI())) {
                            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
                            DataCenter dataCenter = window.getDataCenter();
                            InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, dataCenter);
                            if (dataCenter != null && !DataCenterMiddlewareExKt.isMiddlewarePortrait(dataCenter, true)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z2 = !z;
                            Ref.IntRef intRef = new Ref.IntRef();
                            MiddlewareRoomContext.y8.getClass();
                            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
                            if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtJm1 = middlewareRoomContextLIZ.jm1()) != null && interfaceC1162204ZtJm1.getValue().booleanValue() && new SSettingKey<Boolean>() { // from class: X.06Eh
                                {
                                    Boolean bool = Boolean.FALSE;
                                }
                            }.getValue().booleanValue()) {
                                iLJIIIIZZ = UtilityKotlinExtentionsKt.LJIIJ(128);
                            } else if (!z2) {
                                iLJIIIIZZ = UtilityKotlinExtentionsKt.LJIIJ(76);
                            } else if (interfaceC1591810rPsLJFF != null && interfaceC1591810rPsLJFF.x0() && Intrinsics.areEqual(interfaceC1591810rPsLJFF.LLJJIJIIJIL(), Boolean.TRUE)) {
                                int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(54);
                                if (interfaceC1591810rPsLJFF != null) {
                                    fLLLFF = interfaceC1591810rPsLJFF.LLLFF();
                                } else {
                                    fLLLFF = 0.0f;
                                }
                                iLJIIIIZZ = iLJIIJ2 + C1621630sBy.LIZJ(fLLLFF);
                            } else {
                                iLJIIIIZZ = C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(Boolean.valueOf(DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false))));
                            }
                            intRef.element = iLJIIIIZZ;
                            if (PadConfigUtils.LIZJ()) {
                                intRef.element += C1621630sBy.LIZJ(8.0f);
                            }
                            CardConstraint cardConstraint = new CardConstraint(UtilityKotlinExtentionsKt.LJIIJ(112), -2);
                            cardConstraint.LIZ(new ALambdaS132S0101000_32(iLJIIJ, intRef, 0));
                            cardConstraint.LIZIZ(CardConstraint.Position.BottomRight);
                            window.LJJIJL(cardConstraint);
                        }
                        viewGroupLIZIZ = LIZ(context);
                        viewGroupLIZIZ.setBackgroundColor(1711276032);
                    }
                }
                viewGroupLIZIZ = null;
            }
            onLoaded.invoke(window, viewGroupLIZIZ, widgetElementLIZ);
        }
        if (viewGroupLIZIZ != null) {
            LIZJ(viewGroupLIZIZ, window.LJJI());
            viewGroupLIZIZ.setTag(R.id._1gf_res_0x7f0ab2c3, "cardContainer");
            window.h = viewGroupLIZIZ;
            if (!window.i) {
                window.LJJIJIIJIL(viewGroupLIZIZ);
                window.i = true;
            }
            ViewParent parent2 = viewGroupLIZIZ.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroupLIZIZ);
            }
            if (CollectionsKt___CollectionsKt.contains(this.LIZIZ, window.b)) {
                rootView.addView(viewGroupLIZIZ, 0);
            } else {
                rootView.addView(viewGroupLIZIZ);
            }
        }
        onLoaded.invoke(window, viewGroupLIZIZ, widgetElementLIZ);
    }
}
