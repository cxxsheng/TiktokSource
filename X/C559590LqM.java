package X;

import Y.ACListenerS50S0100000_13;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559590LqM extends BaseAiInputPresenter {
    public TextView i;
    public SearchEditText j;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwe);
        this.i = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS50S0100000_13(this, 279));
        }
        SearchEditText searchEditText = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
        this.j = searchEditText;
        if (searchEditText != null) {
            searchEditText.addTextChangedListener(new TextWatcher() { // from class: X.0LqN
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    Editable text;
                    float fMeasureText;
                    TextPaint paint;
                    C559590LqM c559590LqM = this.a;
                    SearchEditText searchEditText2 = c559590LqM.j;
                    if (searchEditText2 != null) {
                        text = searchEditText2.getText();
                    } else {
                        text = null;
                    }
                    String strValueOf = String.valueOf(text);
                    float fLIZIZ = C14HI.LIZIZ(QPresenterKt.getActivity(c559590LqM), null, null) * 0.67f;
                    if (!StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "\n", false, 2, (Object) null)) {
                        SearchEditText searchEditText3 = c559590LqM.j;
                        if (searchEditText3 != null && (paint = searchEditText3.getPaint()) != null) {
                            fMeasureText = paint.measureText(strValueOf);
                        } else {
                            fMeasureText = 0.0f;
                        }
                        if (fMeasureText <= fLIZIZ) {
                            TextView textView2 = this.a.i;
                            if (textView2 != null) {
                                textView2.setVisibility(8);
                                return;
                            }
                            return;
                        }
                    }
                    TextView textView3 = this.a.i;
                    if (textView3 == null) {
                        return;
                    }
                    textView3.setVisibility(0);
                }
            });
        }
    }
}
