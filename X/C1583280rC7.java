package X;

import android.app.Activity;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.widget.EditText;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: X.0rC7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583280rC7 {
    public static final TokenCert LIZ;
    public static final TokenCert LIZIZ;
    public static final TokenCert LIZJ;
    public static final TokenCert LIZLLL;
    public static final TokenCert LJ;
    public static final Boolean LJFF;
    public static final Integer LJI;

    static {
        TokenCert.Companion companion = TokenCert.Companion;
        LIZ = companion.with("bpea-live_audiocomment_check_permssion_v1");
        LIZIZ = companion.with("bpea-live_audiocomment_req_permssion");
        LIZJ = companion.with("bpea-live_audio_comment_record");
        LIZLLL = companion.with("bpea-live_audio_comment_record_stop");
        LJ = companion.with("bpea-live_audio_comment_record_release");
        LJFF = new SettingKey<Boolean>() { // from class: X.081t
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        LJI = C1583260rC5.LIZ.getValue();
    }

    public static int LIZLLL(boolean z) {
        if (z) {
            return 15;
        }
        Integer MAX_INPUT_LENGTH = LJI;
        Intrinsics.checkNotNullExpressionValue(MAX_INPUT_LENGTH, "MAX_INPUT_LENGTH");
        return MAX_INPUT_LENGTH.intValue();
    }

    public static void LJ(boolean z) {
        String strLJJIIJ;
        if (z) {
            strLJJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f119b20);
        } else {
            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119a83, LJI);
        }
        ToastUtil.centerToast(strLJJIIJ, 1);
    }

    public static boolean LIZIZ(Activity activity) {
        if (!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
            if (activity == null) {
                ToastUtil.centerToast(R.string.__res_0x7f119469);
                return false;
            }
            IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11a562));
            builder.setSource("comment_live");
            builder.setFromType(1000);
            iMiddlewareUserCenterUser.login(activity, builder.build()).subscribe(new LiveEmptyObserver());
            return false;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().interceptOperation(LiveInteractFunction.COMMENT)) {
            C1582890rBU.LIZIZ("v3 send click error, user intercepted");
            return false;
        }
        return true;
    }

    public static int LIZJ(EditText editText, boolean z) {
        int trimmedLength;
        int i;
        Integer num;
        String strLJJIIJ;
        int iMin;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(editText, "editText");
        CharSequence charSequence = "";
        if (LJFF.booleanValue()) {
            Editable text = editText.getText();
            if (text != null) {
                charSequence = text;
            }
            trimmedLength = TextUtils.getTrimmedLength(charSequence);
            int iLIZLLL = LIZLLL(z);
            C1584780rEX c1584780rEXLIZ = C1584770rEW.LIZ(text, iLIZLLL);
            if (c1584780rEXLIZ != null) {
                i2 = c1584780rEXLIZ.LIZ;
                trimmedLength = c1584780rEXLIZ.LIZIZ;
            } else {
                i2 = 0;
            }
            if (trimmedLength > iLIZLLL) {
                editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(charSequence.length())});
            } else {
                editText.setFilters(new InputFilter[0]);
            }
            if (trimmedLength > iLIZLLL) {
                LJ(z);
                int length = charSequence.length();
                if (i2 != 0) {
                    iLIZLLL = Math.min(i2, length);
                } else {
                    Iterator it = ((ArrayList) C1585130rF6.LJ(charSequence)).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C1585140rF7 c1585140rF7 = (C1585140rF7) it.next();
                        if (c1585140rF7.LIZJ > iLIZLLL && iLIZLLL >= (i3 = c1585140rF7.LIZIZ)) {
                            iLIZLLL = i3;
                            break;
                        }
                    }
                }
                editText.setText(charSequence.subSequence(0, iLIZLLL));
                try {
                    editText.setSelection(editText.getText().length());
                    return iLIZLLL;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.ut.com168", "chtelenv2", "java/lang/Exception", ProfileManager.VERSION);
                    LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                    StackTraceElement[] stackTrace = e.getStackTrace();
                    liveTraceLoggerInst.getClass();
                    AbstractC212611182c.LJIILJJIL(stackTrace, 6);
                    return iLIZLLL;
                }
            }
        } else {
            Editable text2 = editText.getText();
            if (text2 != null) {
                charSequence = text2;
            }
            trimmedLength = TextUtils.getTrimmedLength(charSequence);
            Integer MAX_INPUT_LENGTH = LJI;
            Intrinsics.checkNotNullExpressionValue(MAX_INPUT_LENGTH, "MAX_INPUT_LENGTH");
            C1584780rEX c1584780rEXLIZ2 = C1584770rEW.LIZ(text2, MAX_INPUT_LENGTH.intValue());
            if (c1584780rEXLIZ2 != null) {
                i = c1584780rEXLIZ2.LIZ;
                trimmedLength = c1584780rEXLIZ2.LIZIZ;
            } else {
                i = 0;
            }
            if (z) {
                num = 15;
            } else {
                num = MAX_INPUT_LENGTH;
            }
            if (trimmedLength > num.intValue()) {
                editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(charSequence.length())});
            } else {
                editText.setFilters(new InputFilter[0]);
            }
            if (trimmedLength > num.intValue()) {
                if (z) {
                    strLJJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f119b20);
                } else {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119a83, MAX_INPUT_LENGTH);
                }
                ToastUtil.centerToast(strLJJIIJ, 1);
                int length2 = charSequence.length();
                if (!z && i != 0) {
                    iMin = Math.min(i, length2);
                } else {
                    List<C1585140rF7> listLJ = C1585130rF6.LJ(charSequence);
                    Intrinsics.checkNotNull(num);
                    int iIntValue = num.intValue();
                    Iterator it2 = ((ArrayList) listLJ).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            C1585140rF7 c1585140rF72 = (C1585140rF7) it2.next();
                            if (c1585140rF72.LIZJ > iIntValue && iIntValue >= (iMin = c1585140rF72.LIZIZ)) {
                                break;
                            }
                        } else {
                            iMin = iIntValue;
                            break;
                        }
                    }
                }
                editText.setText(charSequence.subSequence(0, iMin));
                try {
                    editText.setSelection(editText.getText().length());
                    return iMin;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.int.com4.new18.ut.com168", "chtelen", "java/lang/Exception", ProfileManager.VERSION);
                    LiveTraceLogger liveTraceLoggerInst2 = LiveTraceLogger.inst();
                    StackTraceElement[] stackTrace2 = e2.getStackTrace();
                    liveTraceLoggerInst2.getClass();
                    AbstractC212611182c.LJIILJJIL(stackTrace2, 6);
                    return iMin;
                }
            }
        }
        return trimmedLength;
    }

    public static void LIZ(List originList, int i, List result, StringBuilder sb) {
        Intrinsics.checkNotNullParameter(originList, "originList");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(sb, "sb");
        if (i == originList.size()) {
            Iterator it = originList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ((ArrayList) result).add(string);
            StringsKt.clear(sb);
            return;
        }
        int size = originList.size();
        for (int i2 = i; i2 < size; i2++) {
            Collections.swap(originList, i2, i);
            LIZ(originList, i + 1, result, sb);
            Collections.swap(originList, i2, i);
        }
    }
}
