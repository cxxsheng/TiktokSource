package X;

import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsMateApplyConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MateApplyInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ufq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1717030ufq extends AbstractC1716970ufk implements InterfaceC1716930ufg {
    public final SessionInfo d;
    public final Function0<Unit> e;
    public final Function0<Unit> f;
    public final Function1<? super C1717030ufq, Unit> g;
    public final ImageView h;
    public boolean i;
    public ExternalRefInfo j;
    public final LinearLayout k;

    public void LJ(HalfFastReplyInfo refInfo) {
        Intrinsics.checkNotNullParameter(refInfo, "refInfo");
    }

    @Override // X.InterfaceC1716930ufg
    public final Message getRefMsg() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgAwemeStatusChange(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgCracking(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgDeleted(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgEdited(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgHidden(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgReCalled(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final void updateByCurMsg() {
    }

    @Override // X.InterfaceC1716930ufg
    public final View getContainerView() {
        return this.a;
    }

    @Override // X.InterfaceC1716930ufg
    public final View getDividerLine() {
        return this.b;
    }

    @Override // X.InterfaceC1716930ufg
    public final ExternalRefInfo getExternalRef() {
        return this.j;
    }

    @Override // X.InterfaceC1716930ufg
    public final void panelClear() {
        LIZJ();
    }

    @Override // X.InterfaceC1716930ufg
    public final void hideNow() {
        this.a.setVisibility(8);
    }

    @Override // X.InterfaceC1716930ufg
    public final void showNow() {
        this.a.setVisibility(0);
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LIZJ() {
        this.a.setVisibility(8);
        this.c.setText("");
        this.j = null;
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean hasContent() {
        ExternalRefInfo externalRefInfo;
        MateApplyInfo mateApplyInfo;
        List<String> applyMessages;
        if (this.j == null) {
            return false;
        }
        CharSequence text = this.c.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() <= 0 && ((externalRefInfo = this.j) == null || (mateApplyInfo = externalRefInfo.getMateApplyInfo()) == null || (applyMessages = mateApplyInfo.getApplyMessages()) == null || !(!applyMessages.isEmpty()))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1716930ufg
    public final void onActivateStatusChange(boolean z) {
        this.i = z;
        LIZIZ(!z);
    }

    public String LIZLLL(HalfFastReplyInfo refInfo) {
        Intrinsics.checkNotNullParameter(refInfo, "refInfo");
        String string = this.a.getContext().getString(R.string.__res_0x7f113c89);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public void LIZIZ(boolean z) {
        C1865790yXm.LJIILJJIL();
        this.b.setBackgroundResource(R.drawable.im_bg_ref_msg_line_opt);
        DmtTextView dmtTextView = this.c;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060198));
        this.h.setBackgroundResource(R.drawable.im_ic_ref_msg_icon);
    }

    @Override // X.InterfaceC1716930ufg
    public final void bindView(Object value) {
        List<String> listEmptyList;
        MateApplyInfo mateApplyInfo;
        String strLIZLLL;
        MateApplyInfo mateApplyInfo2;
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof HalfFastReplyInfo) {
            this.a.setVisibility(0);
            HalfFastReplyInfo halfFastReplyInfo = (HalfFastReplyInfo) value;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._249_res_0x7f0abcf5);
            if (textView != null) {
                ExternalRefInfo externalRef = halfFastReplyInfo.getExternalRef();
                if (externalRef != null && externalRef.getMateApplyInfo() != null) {
                    ExternalRefInfo externalRef2 = halfFastReplyInfo.getExternalRef();
                    if (externalRef2 == null || (mateApplyInfo2 = externalRef2.getMateApplyInfo()) == null || (strLIZLLL = mateApplyInfo2.getRefTitle()) == null) {
                        strLIZLLL = SettingsMateApplyConfig.LIZ().LJFF();
                    }
                } else {
                    strLIZLLL = LIZLLL(halfFastReplyInfo);
                }
                textView.setText(strLIZLLL);
            }
            ExternalRefInfo externalRef3 = halfFastReplyInfo.getExternalRef();
            this.j = externalRef3;
            if (externalRef3 != null) {
                boolean z = !this.i;
                String hintContent = halfFastReplyInfo.getHintContent();
                String str = "";
                if (hintContent == null) {
                    hintContent = "";
                }
                ExternalRefInfo externalRef4 = halfFastReplyInfo.getExternalRef();
                if (externalRef4 == null || (mateApplyInfo = externalRef4.getMateApplyInfo()) == null || (listEmptyList = mateApplyInfo.getApplyMessages()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<String> listTake = CollectionsKt___CollectionsKt.take(listEmptyList, SettingsMateApplyConfig.LIZ().LIZJ());
                if (!listTake.isEmpty()) {
                    LIZIZ(z);
                    String strLIZ = C576270McA.LIZ(this.d.getConversationId(), Boolean.FALSE, halfFastReplyInfo.getExternalRef());
                    if (strLIZ != null) {
                        str = strLIZ;
                    }
                    LinearLayout linearLayout = this.k;
                    if (linearLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                    }
                    for (String str2 : listTake) {
                        DmtTextView dmtTextView = new DmtTextView(this.a.getContext());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(": ");
                        sb.append(str2);
                        dmtTextView.setText(StringBuilderCache.release(sb));
                        dmtTextView.setMaxLines(SettingsMateApplyConfig.LIZ().LIZIZ());
                        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                        dmtTextView.setTextSize(1, 14.0f);
                        Intrinsics.checkNotNullExpressionValue(dmtTextView.getRootView().getContext(), "getContext(...)");
                        dmtTextView.setLineSpacing(ZoomUtils.LJFF(r1, 4.0f), 1.0f);
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getRootView().getContext(), R.color.__res_0x7f060198));
                        LinearLayout linearLayout2 = this.k;
                        if (linearLayout2 != null) {
                            linearLayout2.addView(dmtTextView, new LinearLayout.LayoutParams(-1, -2));
                        }
                    }
                    Function0<Unit> function0 = this.f;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    LJ(halfFastReplyInfo);
                    this.c.setVisibility(8);
                    return;
                }
                if (hintContent.length() > 0) {
                    if (StringsKt__StringsKt.isBlank(hintContent)) {
                        this.c.setVisibility(8);
                    } else {
                        this.c.setVisibility(0);
                        this.c.setText(hintContent);
                        if (hintContent.length() <= Constants.LIZLLL) {
                            EmojiViewHelper.LJII(this.c, "RefMsgPanel.setHintContent", "other");
                        }
                    }
                    LIZIZ(z);
                    Function0<Unit> function02 = this.f;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    LJ(halfFastReplyInfo);
                    LinearLayout linearLayout3 = this.k;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                        return;
                    }
                    return;
                }
                this.a.setVisibility(8);
                IMLog2.LIZJ(IMModuleTag.FAST_REPLY, "updateRefInfo but  no hintContent");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1717030ufq(View rootView, SessionInfo sessionInfo, Function0<Unit> function0, Function0<Unit> function02, Function1<? super C1717030ufq, Unit> function1) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.d = sessionInfo;
        this.e = function0;
        this.f = function02;
        this.g = function1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._249_res_0x7f0abcf5);
        this.k = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hint_list);
        if (!C1865790yXm.LJIILJJIL()) {
            this.i = true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2520));
        C1710470uVG.LIZ(imageView);
        C1435805cv.LIZJ(imageView, rootView.getContext().getString(R.string.__res_0x7f113e4e));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        this.c.setMaxLines(1);
    }
}
