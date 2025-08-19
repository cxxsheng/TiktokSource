package X;

import bolts.Task;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FDV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FDV {
    public static WeakReference<INLEMediaSession> LIZ;
    public static boolean LIZIZ;
    public static Task<Object> LIZJ;
    public static final C1FDW LIZLLL = new C1FE0() { // from class: X.1FDW
        @Override // X.C1FE0
        public final long LIZ() {
            INLEMediaSession iNLEMediaSession;
            INLEMediaRuntime iNLEMediaRuntimeLJI;
            WeakReference<INLEMediaSession> weakReference = C1FDV.LIZ;
            if (weakReference != null && (iNLEMediaSession = weakReference.get()) != null && (iNLEMediaRuntimeLJI = iNLEMediaSession.LJI()) != null) {
                return iNLEMediaRuntimeLJI.LJJIZ(C1FDV.LIZIZ);
            }
            return -1L;
        }

        @Override // X.C1FE0
        public final boolean LIZIZ(String exportPath) {
            INLEMediaSession iNLEMediaSession;
            Intrinsics.checkNotNullParameter(exportPath, "exportPath");
            WeakReference<INLEMediaSession> weakReference = C1FDV.LIZ;
            if (weakReference == null || (iNLEMediaSession = weakReference.get()) == null || iNLEMediaSession.LJI().LJJJJI(exportPath, C1FDV.LIZIZ) != 0) {
                return false;
            }
            return true;
        }
    };
    public static Pair<String, ? extends C2307341FDd> LJ;

    public static C2307341FDd LIZ(String str) {
        String first;
        if (str == null || !C1FE4.LIZ()) {
            return null;
        }
        Pair<String, ? extends C2307341FDd> pair = LJ;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(first, str)) {
            Pair<String, ? extends C2307341FDd> pair2 = LJ;
            if (pair2 == null) {
                return null;
            }
            return pair2.getSecond();
        }
        C2307341FDd c2307341FDd = new C2307341FDd(str);
        UIAnnotationErrorCode uIAnnotationErrorCodeLJ = c2307341FDd.LJ();
        if (uIAnnotationErrorCodeLJ == UIAnnotationErrorCode.UIAnnotationErrorCode_None) {
            LJ = new Pair<>(str, c2307341FDd);
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#getParse errorCode:");
        sb.append(uIAnnotationErrorCodeLJ);
        C1G59.LJII(c1776250wDM, "CustomizedPropParser", StringBuilderCache.release(sb));
        return c2307341FDd;
    }

    public static void LIZIZ(INLEMediaSession editor, boolean z) {
        INLEMediaSession iNLEMediaSession;
        Intrinsics.checkNotNullParameter(editor, "editor");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEditor isGlobal: ");
        sb.append(z);
        C1G59.LJII(c1776250wDM, "CustomizedPropParser", StringBuilderCache.release(sb));
        LIZIZ = z;
        WeakReference<INLEMediaSession> weakReference = LIZ;
        INLEMediaSession iNLEMediaSession2 = null;
        if (weakReference != null) {
            iNLEMediaSession = weakReference.get();
        } else {
            iNLEMediaSession = null;
        }
        C1FDW c1fdw = LIZLLL;
        if (iNLEMediaSession != null) {
            WeakReference<INLEMediaSession> weakReference2 = LIZ;
            if (weakReference2 != null) {
                iNLEMediaSession2 = weakReference2.get();
            }
            if (Intrinsics.areEqual(iNLEMediaSession2, editor) && Intrinsics.areEqual(C1FDM.LIZ, c1fdw)) {
                return;
            }
        }
        LIZ = new WeakReference<>(editor);
        if (C1FDM.LIZ != c1fdw) {
            synchronized (C1FDM.class) {
                if (C1FDM.LIZ == c1fdw) {
                    return;
                }
                C1FDM.LIZ = c1fdw;
            }
        }
    }
}
