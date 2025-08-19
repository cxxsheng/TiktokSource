package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S1400000_2;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImChatStorageCleanSetting;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.05el, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1447205el implements InterfaceC1447305em {
    public final List<C1433305cW> LIZ;
    public final AttachmentType LIZIZ;
    public final FragmentActivity LIZJ;

    /* JADX WARN: Type inference failed for: r3v5, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    @Override // X.InterfaceC1447305em
    public final void LIZ(Function2<? super Long, ? super String, Unit> actionCallback) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.LongRef longRef = new Ref.LongRef();
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            longRef.element += ((C1433305cW) it.next()).LIZ(this.LIZIZ, true);
        }
        String strLIZ = C1447705eq.LIZ(longRef.element);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(this.LIZJ, 0);
        ImageView topBannerView = duxInfoPanelView.getTopBannerView();
        ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
        String strReplace$default2 = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            AhaUtil.Companion.getClass();
            marginLayoutParams.width = C1865690yXc.LIZ(80.0f);
            marginLayoutParams.height = C1865690yXc.LIZ(80.0f);
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBannerView, marginLayoutParams);
        topBannerView.setImageResource(R.drawable.im_chat_clean_storage_logo);
        duxInfoPanelView.setBackgroundColor(-1);
        duxInfoPanelView.setTitle(ImChatStorageCleanSetting.LIZIZ().LJIIJJI());
        String strLJIIJ = ImChatStorageCleanSetting.LIZIZ().LJIIJ();
        if (strLJIIJ != null) {
            strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strLJIIJ, "{size}", strLIZ, false, 4, (Object) null);
        }
        duxInfoPanelView.setDesc(strReplace$default2);
        Context context = duxInfoPanelView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1057803y9 c1057803y9 = new C1057803y9(context);
        String strLJIIIIZZ = ImChatStorageCleanSetting.LIZIZ().LJIIIIZZ();
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = c1057803y9.getContext().getString(R.string.__res_0x7f110cca);
            Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "getString(...)");
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(objectRef, 2471);
        c1057803y9.a.setText(strLJIIIIZZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1057803y9.a, aCListenerS40S0100000_2);
        String strLJIIIZ = ImChatStorageCleanSetting.LIZIZ().LJIIIZ();
        if (strLJIIIZ == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJIIIZ, "{size}", strLIZ, false, 4, (Object) null)) == null) {
            strReplace$default = "";
        }
        ACListenerS4S1400000_2 aCListenerS4S1400000_2 = new ACListenerS4S1400000_2(objectRef, this, longRef, actionCallback, strLIZ, 4);
        c1057803y9.b.setText(strReplace$default);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1057803y9.b, aCListenerS4S1400000_2);
        duxInfoPanelView.setBottomActionView(c1057803y9, true);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(this.LIZJ, null, null, false, false, 30, null);
        basicPanelDefaultHeader.LJFF(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(basicPanelDefaultHeader.LJII, new ACListenerS40S0100000_2(objectRef, 2470));
        builder.header(basicPanelDefaultHeader);
        builder.content(duxInfoPanelView);
        builder.useToneBg(true);
        ?? Build = builder.build();
        objectRef.element = Build;
        Build.show(this.LIZJ.getSupportFragmentManager(), "");
    }

    public C1447205el(List selectedListNoAttachment, AttachmentType currentSelectedType, ChatCleanStorageActivity context) {
        Intrinsics.checkNotNullParameter(selectedListNoAttachment, "selectedListNoAttachment");
        Intrinsics.checkNotNullParameter(currentSelectedType, "currentSelectedType");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = selectedListNoAttachment;
        this.LIZIZ = currentSelectedType;
        this.LIZJ = context;
    }
}
