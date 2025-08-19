package com.bytedance.android.live.liveinteract.linkpanel.viewholder;

import X.C05F3;
import X.C1621630sBy;
import X.C309360Bxj;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.viewbinder.ApplyTitlePanelType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public final class TalkRoomNormalApplyTitleViewHolder extends RecyclerView.ViewHolder {
    public final BaseTalkApplyListPresenter a;
    public final LinkedList<?> b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final boolean j;
    public final boolean k;
    public LiveBubbleView l;

    public final TextView i2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final ImageView j2() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final TextView l2() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public static int k2(ApplyTitlePanelType applyTitlePanelType) {
        Integer numLIZ = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE.LIZ();
        if (numLIZ != null) {
            if (numLIZ.intValue() == 41) {
                return R.string.__res_0x7f113611;
            }
            if (numLIZ.intValue() != 40 && numLIZ.intValue() == 42) {
                if (applyTitlePanelType == ApplyTitlePanelType.GUEST_APPLY) {
                    return R.string.__res_0x7f11659d;
                }
                return R.string.__res_0x7f11659c;
            }
            return R.string.__res_0x7f11b81d;
        }
        return R.string.__res_0x7f11b81d;
    }

    public final void o2(TextView textView, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (z) {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f0869e8, 0);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TalkRoomNormalApplyTitleViewHolder(View itemView, BaseTalkApplyListPresenter baseTalkApplyListPresenter, LinkedList<?> linkedList) {
        boolean zBooleanValue;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = baseTalkApplyListPresenter;
        this.b = linkedList;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 103));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 99));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 104));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 105));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 101));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 100));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 102));
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.j = zBooleanValue;
        this.k = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
    }

    public final void h2(boolean z, int i, ApplyTitlePanelType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    UtilityKotlinExtentionsKt.LJIJI(j2());
                    UtilityKotlinExtentionsKt.LJIJI(l2());
                    if (!this.k && !this.j) {
                        Object value = this.i.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        UtilityKotlinExtentionsKt.LJIL((View) value);
                    } else {
                        Object value2 = this.i.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        UtilityKotlinExtentionsKt.LJIJI((View) value2);
                    }
                    i2().setText(C1621630sBy.LJJIII(R.string.__res_0x7f116363));
                    return;
                }
                return;
            }
            this.itemView.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e26));
            if (this.j) {
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && iInteractService.getCurrentScene() == 4) {
                    j2().setVisibility(8);
                    LayoutParamExtensionsKt.LJIILIIL(l2(), C1621630sBy.LIZJ(0.0f));
                } else {
                    Object value3 = this.e.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 237)));
                }
                if (z) {
                    i2().setText(R.string.__res_0x7f116363);
                } else {
                    i2().setText(R.string.__res_0x7f11227c);
                }
                l2().setText(k2(panelType));
                return;
            }
            Object value4 = this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            UtilityKotlinExtentionsKt.LJIJI((View) value4);
            LayoutParamExtensionsKt.LJIILIIL(l2(), C1621630sBy.LIZJ(0.0f));
            j2().setVisibility(8);
            if (z) {
                i2().setText(R.string.__res_0x7f116363);
            } else {
                i2().setText(R.string.__res_0x7f1106a3);
            }
            l2().setText(k2(panelType));
            return;
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        j2().setVisibility(8);
        LayoutParamExtensionsKt.LJIILIIL(l2(), C1621630sBy.LIZJ(0.0f));
        if (this.j) {
            Object value5 = this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((View) value5).setVisibility(8);
            itemView.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e2d));
            i2().setText(R.string.__res_0x7f116b97);
            return;
        }
        i2().setText(R.string.__res_0x7f116b97);
        l2().setText(R.string.__res_0x7f116b98);
    }

    public static final void m2(Ref.ObjectRef<TextView> objectRef, TalkRoomNormalApplyTitleViewHolder talkRoomNormalApplyTitleViewHolder, Ref.ObjectRef<TextView> objectRef2, Ref.ObjectRef<TextView> objectRef3, int i) {
        switch (i) {
            case 40:
                TextView textView = objectRef.element;
                if (textView != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView, true);
                }
                TextView textView2 = objectRef2.element;
                if (textView2 != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView2, false);
                }
                TextView textView3 = objectRef3.element;
                if (textView3 != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView3, false);
                    break;
                }
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                TextView textView4 = objectRef.element;
                if (textView4 != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView4, false);
                }
                TextView textView5 = objectRef2.element;
                if (textView5 != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView5, true);
                }
                TextView textView6 = objectRef3.element;
                if (textView6 != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView6, false);
                    break;
                }
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                TextView textView7 = objectRef.element;
                if (textView7 != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView7, false);
                }
                TextView textView8 = objectRef2.element;
                if (textView8 != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView8, false);
                }
                TextView textView9 = objectRef3.element;
                if (textView9 != null) {
                    talkRoomNormalApplyTitleViewHolder.o2(textView9, true);
                    break;
                }
                break;
        }
    }
}
