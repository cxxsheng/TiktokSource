package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0McT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C576460McT extends AbstractC576280McB {
    public static final int l = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f0706d2);

    /* renamed from: m, reason: collision with root package name */
    public static final int f1803m = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f0706d1);
    public DmtTextView i;
    public final C0MYS j;
    public final int k;

    @Override // X.AbstractC576280McB
    public final boolean LIZJ() {
        return true;
    }

    public int LJIJJ() {
        return this.k;
    }

    @Override // X.AbstractC576280McB
    public final C571770MNw LJIIL() {
        return new C571770MNw(R.id.tv_hint, false, false, 6);
    }

    @Override // X.AbstractC576280McB
    public void LJFF() throws Throwable {
        DmtTextView dmtTextView;
        super.LJFF();
        View view = this.d;
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_hint);
        } else {
            dmtTextView = null;
        }
        this.i = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setMaxWidth(LJIJJ());
        }
    }

    public void LJIJJLI(RefMsgHint refMsgHint) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        CharSequence content = refMsgHint.getContent();
        if (content == null) {
            content = "";
        }
        if (Intrinsics.areEqual(refMsgHint.isEdit(), Boolean.TRUE)) {
            C576840Md5 c576840Md5 = MessageEditManager.l;
            Context context = this.f;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            c576840Md5.getClass();
            content = C576840Md5.LIZ(context, spannableStringBuilder, false);
        }
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            dmtTextView.setText(content);
        }
        if (content.length() <= Constants.LIZLLL) {
            EmojiViewHelper.LJII(this.i, "TextSireCell2.bind", "chat_room_msg");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C576460McT(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c6a);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.j = MessageCellStyleHelper.LIZ(false);
        this.k = (C1743720vMt.LIZ(0, this.f, false) - l) - f1803m;
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        LJIJJLI(refMsgHint);
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && interfaceC576170Mc0.isWallpaperFinalSet()) {
            View view = this.d;
            if (view != null) {
                view.setBackgroundResource(this.j.LIZJ);
                return;
            }
            return;
        }
        View view2 = this.d;
        if (view2 == null) {
            return;
        }
        view2.setBackgroundResource(this.j.LIZ);
    }
}
