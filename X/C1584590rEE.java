package X;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.widget.EditText;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.interactivity.api.comment.CommonInputParams;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rEE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584590rEE {
    public final EditText LIZ;
    public final CommonInputParams LIZIZ;
    public InputFilter LIZJ;
    public int LIZLLL;

    public C1584590rEE(EditText inputEditText, CommonInputParams commonInputParams) {
        Intrinsics.checkNotNullParameter(inputEditText, "inputEditText");
        Intrinsics.checkNotNullParameter(commonInputParams, "commonInputParams");
        this.LIZ = inputEditText;
        this.LIZIZ = commonInputParams;
        inputEditText.addTextChangedListener(new TextWatcherAdapter() { // from class: X.0rED
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                int i;
                int i2;
                super.afterTextChanged(editable);
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                int iMin = this.a.LIZIZ.e;
                int trimmedLength = TextUtils.getTrimmedLength(string);
                C1584790rEY c1584790rEYLIZ = C1584760rEV.LIZ(iMin, editable, true);
                if (c1584790rEYLIZ != null) {
                    i = c1584790rEYLIZ.LIZ;
                    trimmedLength = c1584790rEYLIZ.LIZIZ;
                } else {
                    i = 0;
                }
                C1584590rEE c1584590rEE = this.a;
                c1584590rEE.LIZLLL = trimmedLength;
                if (trimmedLength > iMin) {
                    EditText editText = c1584590rEE.LIZ;
                    InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(string.length());
                    c1584590rEE.LIZJ = lengthFilter;
                    editText.setFilters(new InputFilter[]{lengthFilter});
                } else {
                    EditText editText2 = c1584590rEE.LIZ;
                    if (c1584590rEE.LIZJ != null) {
                        editText2.setFilters(new InputFilter[0]);
                        c1584590rEE.LIZJ = null;
                    }
                }
                if (trimmedLength > iMin) {
                    ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119a83, Integer.valueOf(this.a.LIZIZ.e)), 1);
                    int length = string.length();
                    if (i != 0) {
                        iMin = Math.min(i, length);
                    } else {
                        Iterator it = ((ArrayList) C1585130rF6.LJ(string)).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C1585140rF7 c1585140rF7 = (C1585140rF7) it.next();
                            if (c1585140rF7.LIZJ > iMin && iMin >= (i2 = c1585140rF7.LIZIZ)) {
                                iMin = i2;
                                break;
                            }
                        }
                    }
                    String strSubstring = string.substring(0, iMin);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    this.a.LIZ.setText(strSubstring);
                    try {
                        EditText editText3 = this.a.LIZ;
                        editText3.setSelection(editText3.getText().length());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.ut.InputSizeChecker$1", "aftecha1", "java/lang/Exception", ProfileManager.VERSION);
                        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                        StackTraceElement[] stackTrace = e.getStackTrace();
                        liveTraceLoggerInst.getClass();
                        AbstractC212611182c.LJIILJJIL(stackTrace, 6);
                    }
                }
            }
        });
    }
}
