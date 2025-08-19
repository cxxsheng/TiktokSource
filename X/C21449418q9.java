package X;

import com.bytedance.pitaya.api.bean.PTYError;

/* renamed from: X.18q9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21449418q9 {
    public static C475110IdO LIZ(PTYError pTYError) {
        if (pTYError == null) {
            return null;
        }
        return new C475110IdO(pTYError.getDomain(), pTYError.getCode(), pTYError.getSubCode(), pTYError.getSummary(), pTYError.getStacks());
    }
}
