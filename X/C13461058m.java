package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.058m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13461058m extends RecyclerView.ViewHolder {
    public final Function2<String, Boolean, Unit> a;
    public final SmartCircleImageView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxCheckBox e;
    public final View f;
    public UserLiteStruct g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C13461058m(View itemView, Function2<? super String, ? super Boolean, Unit> onSelectListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onSelectListener, "onSelectListener");
        this.a = onSelectListener;
        this.b = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w0m);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._25k_res_0x7f0abd05);
        DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c9q);
        this.e = duxCheckBox;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pfu);
        if (duxCheckBox != null) {
            duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.05FG
                @Override // X.InterfaceC675100QTh
                public final void LIZ(DuxCheckBox buttonView, boolean z) throws Resources.NotFoundException {
                    int i;
                    Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                    try {
                        Resources resources = buttonView.getResources();
                        if (z) {
                            i = R.string.__res_0x7f111ec6;
                        } else {
                            i = R.string.__res_0x7f111ece;
                        }
                        String string = resources.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C394900FTp.LIZ(buttonView, string);
                    } catch (NullPointerException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con21.syn.v.SyncContactFriendNamesDialogAdapter$ViewHolder$1", "onCheckedChanged", "java/lang/NullPointerException", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 1823));
        if (duxCheckBox != null) {
            duxCheckBox.setClickable(false);
        }
    }
}
