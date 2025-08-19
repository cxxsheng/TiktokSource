package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImEnterChaPicPreloadOptWhiteListSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContentParseExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C577040MdP<T extends BaseContent> extends SplitDataEx<T> {
    public SessionInfo LJI;

    public int LJIIIZ() {
        return 1;
    }

    public List<C1746200vQt> LJIIJ(T t2) {
        return null;
    }

    public final List<C1746200vQt> LJIIJJI() {
        if (ArraysKt___ArraysKt.contains((int[]) ImEnterChaPicPreloadOptWhiteListSettings.LIZIZ.getValue(), this.LIZ.getMsgType())) {
            return null;
        }
        return LJIIJ(this.LIZIZ);
    }

    @Override // X.C0MXR, X.InterfaceC1702790uIs
    public boolean LIZIZ() {
        int consultRole;
        SessionInfo sessionInfo = this.LJI;
        if (sessionInfo != null && true == sessionInfo.isConsultChat()) {
            SessionInfo sessionInfo2 = this.LJI;
            if (sessionInfo2 instanceof IMConsultSessionInfo) {
                IMConsultSessionInfo iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo2;
                int i = C1858710yMM.LIZ;
                if (iMConsultSessionInfo != null) {
                    consultRole = (int) iMConsultSessionInfo.getConsultRole();
                } else {
                    consultRole = -1;
                }
                if (C1858710yMM.LIZJ(consultRole) && C1858710yMM.LIZLLL(C577070MdS.LIZJ(iMConsultSessionInfo, this.LIZ))) {
                    return true;
                }
            }
        }
        return super.LIZIZ();
    }

    @Override // X.C0MXR
    /* renamed from: LJIIL, reason: merged with bridge method [inline-methods] */
    public T LIZLLL() {
        T t2;
        if (!ABContentParseOptExperiment.LIZ() && !ImContentParseExp.LIZ()) {
            boolean z = !this.LIZ.isRecalled();
            if (z) {
                Object contentObj = this.LIZ.getContentObj();
                if ((contentObj instanceof BaseContent) && (t2 = (T) contentObj) != null) {
                    return t2;
                }
            }
            T t3 = (T) LJ();
            if (z) {
                this.LIZ.setContentObj(t3);
            }
            return t3;
        }
        return LJ();
    }

    @Override // X.C0MXR
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public T LJ() {
        T t2;
        if (ABContentParseOptExperiment.LIZ()) {
            boolean z = !this.LIZ.isRecalled();
            if (z) {
                Object contentObj = this.LIZ.getContentObj();
                if ((contentObj instanceof BaseContent) && (t2 = (T) contentObj) != null) {
                    return t2;
                }
            }
            T t3 = (T) super.LJ();
            if (z) {
                this.LIZ.setContentObj(t3);
            }
            return t3;
        }
        return (T) super.LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C577040MdP(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C577040MdP(Message msg, T t2) {
        super(msg, t2);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
