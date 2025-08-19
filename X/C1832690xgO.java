package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.router.SmartRouter;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABCreateGroupTipsHalfPageLink;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckTextInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832690xgO extends AbstractC1832320xfn<C1832690xgO> {
    public final Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Float f3797t;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        final View viewLJIILJJIL = LJIILJJIL();
        LJIJJLI("model", new AbstractC1832210xfc<Object>() { // from class: X.0xgR
            @Override // X.AbstractC1832210xfc
            public final void LIZIZ(Object obj) {
                this.LIZIZ.getClass();
                this.LIZIZ.LJJIIZ(viewLJIILJJIL, C1832690xgO.LJJIIJZLJL(obj));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false);
            }
        });
        Object obj = LJIILLIIL().LIZ.get("model");
        Object obj2 = null;
        if (obj != null) {
            if (!(obj instanceof GroupActionCheckResponse)) {
                obj = null;
            }
            obj2 = obj;
        }
        LJJIIZ(viewLJIILJJIL, LJJIIJZLJL(obj2));
        if (ImSafeGroupBigFontSetting.LIZ()) {
            ViewExtensionKt.setMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id._0l2_res_0x7f0aad4a), UExKt.LIZIZ(16), UExKt.LIZIZ(12), UExKt.LIZIZ(16), 0);
        }
    }

    public static String LJJIIJZLJL(Object obj) {
        String strLIZIZ;
        GroupActionCheckTextInfo groupActionCheckTextInfoLJII;
        if (!(obj instanceof GroupActionCheckResponse)) {
            return null;
        }
        GroupActionCheckResponse groupActionCheckResponse = (GroupActionCheckResponse) obj;
        C562720LvP c562720LvPLJJLJ = groupActionCheckResponse.LJJLJ();
        if (c562720LvPLJJLJ != null && (groupActionCheckTextInfoLJII = c562720LvPLJJLJ.LJII()) != null) {
            strLIZIZ = groupActionCheckTextInfoLJII.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        Integer numLJJLIIIJLJLI = groupActionCheckResponse.LJJLIIIJLJLI();
        if (numLJJLIIIJLJLI == null || numLJJLIIIJLJLI.intValue() != 2 || !IMExtensionsKt.isNonNullOrEmpty(strLIZIZ)) {
            return null;
        }
        return strLIZIZ;
    }

    public C1832690xgO(Float f, Boolean bool) {
        this.s = bool;
        this.f3797t = f;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d16a2, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJJIIZ(final View view, String str) {
        final C1832700xgP c1832700xgPLIZ;
        String source = LJIILLIIL().LIZLLL();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0l2_res_0x7f0aad4a);
        textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.transparent));
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            textView.setText(str);
            return;
        }
        C1832660xgL c1832660xgL = CreatePublicGroupPanelSettings.LIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        C1832660xgL[] c1832660xgLArrLIZIZ = CreatePublicGroupPanelSettings.LIZIZ();
        int length = c1832660xgLArrLIZIZ.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            C1832660xgL c1832660xgL2 = c1832660xgLArrLIZIZ[i];
            if (Intrinsics.areEqual(c1832660xgL2.LJI(), source)) {
                c1832700xgPLIZ = c1832660xgL2.LIZ();
                if (c1832700xgPLIZ == null) {
                    break;
                }
            } else {
                i++;
            }
        }
        C1832660xgL[] c1832660xgLArrLIZIZ2 = CreatePublicGroupPanelSettings.LIZIZ();
        int length2 = c1832660xgLArrLIZIZ2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                break;
            }
            C1832660xgL c1832660xgL3 = c1832660xgLArrLIZIZ2[i2];
            if (Intrinsics.areEqual(c1832660xgL3.LJI(), "base")) {
                c1832700xgPLIZ = c1832660xgL3.LIZ();
                if (c1832700xgPLIZ == null) {
                    break;
                }
            } else {
                i2++;
            }
        }
        c1832700xgPLIZ = CreatePublicGroupPanelSettings.LIZ.LIZ();
        if (c1832700xgPLIZ == null) {
            return;
        }
        String strLIZIZ = c1832700xgPLIZ.LIZIZ();
        String strLIZJ = c1832700xgPLIZ.LIZJ();
        if (IMExtensionsKt.isNonNullOrEmpty(strLIZIZ) && strLIZJ != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) "${link_text}", false, 2, (Object) null)) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZJ, "${link_text}", 0, false, 6, (Object) null);
            Intrinsics.checkNotNull(strLIZIZ);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringsKt__StringsJVMKt.replace(strLIZJ, "${link_text}", strLIZIZ, false));
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0xgQ
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f0601f2));
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View view2) {
                    float fFloatValue;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (Intrinsics.areEqual(this.s, Boolean.TRUE)) {
                        Context context = view2.getContext();
                        float screenHeight = ScreenUtil.INSTANCE.getScreenHeight();
                        Float f = this.f3797t;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                        int iPx2dip = UIUtils.px2dip(context, screenHeight * fFloatValue);
                        int iDip2Px = (int) UIUtils.dip2Px(view2.getContext(), 20.0f);
                        Lazy lazy = ABCreateGroupTipsHalfPageLink.LIZ;
                        SmartRouter.buildRoute(view.getContext(), StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default((String) ABCreateGroupTipsHalfPageLink.LIZ.getValue(), "{height_replace_value}", String.valueOf(iPx2dip), false, 4, (Object) null), "{radius_replace_value}", String.valueOf(iDip2Px), false, 4, (Object) null)).open();
                        return;
                    }
                    SmartRouter.buildRoute(view.getContext(), c1832700xgPLIZ.LIZ()).open();
                }
            }, iIndexOf$default, strLIZIZ.length() + iIndexOf$default, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f0601f2)), iIndexOf$default, strLIZIZ.length() + iIndexOf$default, 33);
            textView.setText(spannableStringBuilder);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        textView.setText(c1832700xgPLIZ.LIZJ());
    }
}
