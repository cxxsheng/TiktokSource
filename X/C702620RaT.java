package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;

/* renamed from: X.0RaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702620RaT {
    public static final int LIZIZ(Intent intent, boolean z) {
        Integer numValueOf;
        if (z) {
            return 0;
        }
        if (intent == null || !intent.hasExtra("live_composer_version") || (numValueOf = Integer.valueOf(intent.getIntExtra("live_composer_version", 0))) == null) {
            return StudioLivePhotoCompileSwitch.LIZIZ() ? 1 : 0;
        }
        return numValueOf.intValue();
    }

    public static int LIZJ(CreationData creationData, Intent intent, int i) {
        boolean zLJJII;
        if ((i & 1) != 0) {
            creationData = null;
        }
        if ((i & 2) != 0) {
            intent = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (creationData != null) {
            zLJJII = C2268221DjV.LIZ().LJIIZILJ().LJJII(creationData);
        } else {
            zLJJII = false;
        }
        int iLIZIZ = LIZIZ(intent, zLJJII);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLivePhotoVersion2 fill CreationData cost ");
        sb.append(jCurrentTimeMillis2);
        sb.append(" ms, version=");
        sb.append(iLIZIZ);
        ToolsLogUtil.i(c1776250wDM, StringBuilderCache.release(sb));
        return iLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[EDGE_INSN: B:121:0x0030->B:10:0x0030 BREAK  A[LOOP:1: B:49:0x00f2->B:122:?], EDGE_INSN: B:116:0x0030->B:10:0x0030 BREAK  A[LOOP:0: B:55:0x0108->B:117:0x0108]] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[EDGE_INSN: B:121:0x0030->B:10:0x0030 BREAK  A[LOOP:1: B:49:0x00f2->B:122:?]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZ(android.content.Intent r39, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r40, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r41) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C702620RaT.LIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):int");
    }
}
