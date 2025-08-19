package X;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareEditPresenter;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.social.at.utils.IMentionHintHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWD, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWD implements TextWatcher {
    public final /* synthetic */ QuickShareEditPresenter a;

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    public C1DWD(QuickShareEditPresenter quickShareEditPresenter) {
        this.a = quickShareEditPresenter;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        MentionEditText mentionEditText;
        MutableLiveData<String> mutableLiveData;
        C2238431CcY c2238431CcY;
        IMentionHintHelper iMentionHintHelper = this.a.f10253m;
        if (iMentionHintHelper != null && iMentionHintHelper.checkIsHandlingMentionHint()) {
            return;
        }
        QuickShareEditPresenter quickShareEditPresenter = this.a;
        quickShareEditPresenter.getClass();
        if (!AccountProxyService.userService().isLogin()) {
            z = false;
        } else {
            DmtEditText dmtEditText = quickShareEditPresenter.h;
            if ((dmtEditText instanceof MentionEditText) && (mentionEditText = (MentionEditText) dmtEditText) != null) {
                mentionEditText.getTextExtraStructList();
            }
            z = true;
        }
        QuickShareEditPresenter quickShareEditPresenter2 = this.a;
        if (!quickShareEditPresenter2.p && !quickShareEditPresenter2.r && !quickShareEditPresenter2.q) {
            if (!z) {
                if (quickShareEditPresenter2.U() && (c2238431CcY = this.a.f) != null) {
                    c2238431CcY.Yk1(new C2238451Cca());
                    return;
                }
                return;
            }
            if (!this.a.U()) {
                return;
            }
            QuickShareEditPresenter quickShareEditPresenter3 = this.a;
            String strV = quickShareEditPresenter3.V(true);
            if (strV == null) {
                C2238431CcY c2238431CcY2 = quickShareEditPresenter3.f;
                if (c2238431CcY2 == null) {
                    return;
                }
                c2238431CcY2.Yk1(new C2238451Cca());
                return;
            }
            C2238431CcY c2238431CcY3 = quickShareEditPresenter3.f;
            if (c2238431CcY3 != null && (mutableLiveData = c2238431CcY3.f4645m) != null) {
                mutableLiveData.postValue(strV);
            }
            C2238431CcY c2238431CcY4 = quickShareEditPresenter3.f;
            if (c2238431CcY4 == null) {
                return;
            }
            c2238431CcY4.Yk1(new C2238471Ccc());
            return;
        }
        quickShareEditPresenter2.q = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        MentionEditText mentionEditText;
        MentionEditText.MentionSpan[] mentionText;
        C2238431CcY c2238431CcY;
        MutableLiveData<List<String>> mutableLiveData;
        if (!TextUtils.isEmpty(charSequence) && i3 == 0) {
            QuickShareEditPresenter quickShareEditPresenter = this.a;
            if (!quickShareEditPresenter.p) {
                int i4 = i2 + i;
                DmtEditText dmtEditText = quickShareEditPresenter.h;
                if (dmtEditText instanceof MentionEditText) {
                    mentionEditText = (MentionEditText) dmtEditText;
                } else {
                    mentionEditText = null;
                }
                boolean z = false;
                z = false;
                if (mentionEditText != null && (mentionText = mentionEditText.getMentionText()) != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = mentionText.length;
                    boolean z2 = false;
                    for (int i5 = 0; i5 < length; i5++) {
                        TextExtraStruct textExtraStruct = mentionText[i5].d;
                        if (textExtraStruct != null && i <= textExtraStruct.getStart() && i4 >= textExtraStruct.getEnd() && !TextUtils.isEmpty(mentionText[i5].a)) {
                            String str = mentionText[i5].a;
                            if (str != null) {
                                arrayList.add(str);
                            }
                            z2 = true;
                        }
                    }
                    if ((!arrayList.isEmpty()) && (c2238431CcY = quickShareEditPresenter.f) != null && (mutableLiveData = c2238431CcY.l) != null) {
                        mutableLiveData.postValue(arrayList);
                    }
                    z = z2;
                }
                quickShareEditPresenter.q = z;
            }
        }
    }
}
