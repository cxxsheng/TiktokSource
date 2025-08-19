package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xo1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863900Xo1 extends C0Y2V<InterfaceC863880Xnz> {
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;

    @Override // X.C0Y2V
    public final void U() {
        getQuery().find(R.id.kor).viewNullable();
        this.c = (TextView) getQuery().find(R.id._12h_res_0x7f0ab63c).viewNullable();
        this.d = (TextView) getQuery().find(R.id.tv_user_name).viewNullable();
        this.e = (TextView) getQuery().find(R.id._2mz_res_0x7f0aba16).viewNullable();
        this.f = (TextView) getQuery().find(R.id._1_j_res_0x7f0ab7f7).viewNullable();
    }

    @Override // X.C0Y2V
    public final void T(QModel qModel) {
        Comment comment;
        String strLIZ;
        InterfaceC863880Xnz interfaceC863880Xnz = (InterfaceC863880Xnz) qModel;
        if (interfaceC863880Xnz != null && (comment = interfaceC863880Xnz.getComment()) != null) {
            User user = comment.getUser();
            int i = 0;
            String str = "";
            if (user == null) {
                TextView textView = this.d;
                if (textView != null) {
                    textView.setText("");
                }
            } else {
                String strLIZLLL = UserNameUtils.LIZLLL(user);
                if (!TextUtils.isEmpty(strLIZLLL)) {
                    TextView textView2 = this.d;
                    if (textView2 != null) {
                        textView2.setText(strLIZLLL);
                    }
                } else {
                    SpannableString spannableStringLIZLLL = C1345890l1E.LIZLLL(getView().getContext(), 0, null, user.getNickname());
                    TextView textView3 = this.d;
                    if (textView3 != null) {
                        textView3.setText(spannableStringLIZLLL);
                    }
                }
                TextView textView4 = this.d;
                if (textView4 != null) {
                    final CharSequence text = textView4.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    ViewCompat.setAccessibilityDelegate(textView4, new AccessibilityDelegateCompat() { // from class: X.093a
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setTooltipText(host.getResources().getString(R.string.__res_0x7f1130e1));
                            host.setContentDescription(text);
                        }
                    });
                }
            }
            if (comment.getCreateTime() <= 0) {
                strLIZ = "";
            } else {
                Context context = getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                strLIZ = C866400Xs3.LIZ(comment.getCreateTime() * 1000, context);
            }
            TextView textView5 = this.c;
            if (textView5 != null) {
                textView5.setText(strLIZ);
            }
            String ipLabel = comment.getIpLabel();
            if (ipLabel != null) {
                str = ipLabel;
            }
            TextView textView6 = this.e;
            if (textView6 != null) {
                textView6.setText(str);
            }
            if (!C10W6.LJIL(comment.getUser())) {
                i = 8;
            }
            TextView textView7 = this.f;
            if (textView7 != null) {
                textView7.setVisibility(i);
            }
        }
    }
}
