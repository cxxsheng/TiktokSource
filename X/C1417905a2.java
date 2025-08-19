package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditFastReplyViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05a2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1417905a2 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int i = 0;
    public ImageView a;
    public EditTextFastReply b;
    public DmtTextView c;
    public int d;
    public final EditFastReplyViewModel e;
    public final C1417805a1 f;
    public final ViewOnFocusChangeListenerC1418005a3 g;
    public final C1418205a5 h;

    public final void h2() {
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.05a1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.05a3] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.05a5] */
    public C1417905a2(final View view) {
        EditFastReplyViewModel editFastReplyViewModel;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = -1;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (context instanceof FragmentActivity) {
            editFastReplyViewModel = (EditFastReplyViewModel) ViewModelProviders.of((FragmentActivity) context).get(EditFastReplyViewModel.class);
        } else {
            editFastReplyViewModel = null;
        }
        this.e = editFastReplyViewModel;
        this.f = new TextWatcher() { // from class: X.05a1
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                EditTextFastReply editTextFastReply;
                String strValueOf = String.valueOf(charSequence);
                if (strValueOf.length() <= 10) {
                    C1417905a2 c1417905a2 = this.a;
                    EditFastReplyViewModel editFastReplyViewModel2 = c1417905a2.e;
                    if (editFastReplyViewModel2 != null) {
                        int i5 = c1417905a2.d;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("change the value is ");
                        sb.append(strValueOf);
                        sb.append(" pos is ");
                        sb.append(i5);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (i5 < editFastReplyViewModel2.a.size()) {
                            C1417205Zv c1417205Zv = editFastReplyViewModel2.a.get(i5);
                            c1417205Zv.getClass();
                            c1417205Zv.LIZ = strValueOf;
                            editFastReplyViewModel2.Yk1();
                        }
                    }
                    if (strValueOf.length() == 0 && (editTextFastReply = this.a.b) != null) {
                        editTextFastReply.setHint(view.getContext().getString(R.string.__res_0x7f11489d, Integer.valueOf(this.a.d + 1)));
                    }
                    this.a.h2();
                    return;
                }
                EditTextFastReply editTextFastReply2 = this.a.b;
                if (editTextFastReply2 != null) {
                    String strSubstring = strValueOf.substring(0, 10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    editTextFastReply2.setText(strSubstring);
                }
                EditTextFastReply editTextFastReply3 = this.a.b;
                if (editTextFastReply3 != null) {
                    editTextFastReply3.setSelection(10);
                }
                C1417905a2 c1417905a22 = this.a;
                DmtTextView dmtTextView = c1417905a22.c;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(0);
                }
                ImageView imageView = c1417905a22.a;
                if (imageView == null) {
                    return;
                }
                imageView.setVisibility(8);
            }
        };
        this.g = new View.OnFocusChangeListener() { // from class: X.05a3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                int selectionStart;
                int selectionEnd = 0;
                if (!z) {
                    DmtTextView dmtTextView = this.a.c;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    }
                    ImageView imageView = this.a.a;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        return;
                    }
                    return;
                }
                C1417905a2 c1417905a2 = this.a;
                EditFastReplyViewModel editFastReplyViewModel2 = c1417905a2.e;
                if (editFastReplyViewModel2 == null) {
                    return;
                }
                EditTextFastReply editTextFastReply = c1417905a2.b;
                if (editTextFastReply != null) {
                    selectionStart = editTextFastReply.getSelectionStart();
                } else {
                    selectionStart = 0;
                }
                EditTextFastReply editTextFastReply2 = this.a.b;
                if (editTextFastReply2 != null) {
                    selectionEnd = editTextFastReply2.getSelectionEnd();
                }
                editFastReplyViewModel2.al1(selectionStart, selectionEnd, this.a.d);
            }
        };
        this.h = new InterfaceC1418305a6() { // from class: X.05a5
            @Override // X.InterfaceC1418305a6
            public final void onChanged(int i2, int i3) {
                C1417905a2 c1417905a2 = this.LIZ;
                EditFastReplyViewModel editFastReplyViewModel2 = c1417905a2.e;
                if (editFastReplyViewModel2 != null) {
                    editFastReplyViewModel2.al1(i2, i3, c1417905a2.d);
                }
            }
        };
        i2(view);
    }

    public void i2(View view) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        this.a = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2361));
        }
        this.b = (EditTextFastReply) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hw9);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_3_res_0x7f0abe0b);
        EditTextFastReply editTextFastReply = this.b;
        if (editTextFastReply != null) {
            editTextFastReply.setOnFocusChangeListener(this.g);
        }
        EditFastReplyViewModel editFastReplyViewModel = this.e;
        if (editFastReplyViewModel != null && (liveData = (LiveData) editFastReplyViewModel.e.getValue()) != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveData.observe((ComponentActivity) context, new AObjectS142S0100000_2(this, 77));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLZIL(int r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6.d = r7
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r1 = r6.b
            if (r1 == 0) goto L10
            X.05a1 r0 = r6.f
            r1.removeTextChangedListener(r0)
        L10:
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r1 = r6.b
            if (r1 == 0) goto L17
            r0 = 0
            r1.e = r0
        L17:
            int r0 = r8.length()
            r1 = 1
            r4 = 0
            if (r0 != 0) goto Lb7
            r0 = 1
        L20:
            r5 = 10
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r3 = r6.b
            if (r3 == 0) goto L44
            android.view.View r0 = r6.itemView
            android.content.Context r2 = r0.getContext()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            int r0 = r6.d
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r4] = r0
            r0 = 2131839133(0x7f11489d, float:1.9311509E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r3.setHint(r0)
        L44:
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r1 = r6.b
            if (r1 == 0) goto L4d
            java.lang.String r0 = ""
            r1.setText(r0)
        L4d:
            r6.h2()
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditFastReplyViewModel r3 = r6.e
            if (r3 == 0) goto L96
            int r1 = r3.i
        L56:
            int r0 = r6.d
            if (r1 != r0) goto L74
            if (r3 == 0) goto L87
            int r2 = r3.j
            int r1 = r3.k
            if (r2 < 0) goto L87
            if (r2 > r1) goto L87
            if (r1 > r5) goto L87
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r0 = r6.b
            if (r0 == 0) goto L6d
            r0.requestFocus()
        L6d:
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r0 = r6.b
            if (r0 == 0) goto L74
            r0.setSelection(r2, r1)
        L74:
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r1 = r6.b
            if (r1 == 0) goto L7d
            X.05a1 r0 = r6.f
            r1.addTextChangedListener(r0)
        L7d:
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r1 = r6.b
            if (r1 == 0) goto L86
            X.05a5 r0 = r6.h
            r1.setEditTextSelectChangedListener(r0)
        L86:
            return
        L87:
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r0 = r6.b
            if (r0 == 0) goto L8e
            r0.requestFocus()
        L8e:
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r0 = r6.b
            if (r0 == 0) goto L74
            r0.setSelection(r4)
            goto L74
        L96:
            r1 = -1
            goto L56
        L98:
            int r0 = r8.length()
            if (r0 <= r5) goto Laf
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r2 = r6.b
            if (r2 == 0) goto L4d
            java.lang.String r1 = r8.substring(r4, r5)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.setText(r1)
            goto L4d
        Laf:
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditTextFastReply r0 = r6.b
            if (r0 == 0) goto L4d
            r0.setText(r8)
            goto L4d
        Lb7:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1417905a2.LLZIL(int, java.lang.String):void");
    }
}
