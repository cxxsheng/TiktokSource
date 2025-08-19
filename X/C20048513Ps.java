package X;

import Y.ARunnableS163S0000000_40;
import android.text.TextUtils;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;

/* renamed from: X.13Ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20048513Ps implements VideoUrlHook {
    public static final String[] a = {"familiar", "personal"};
    public static boolean b;
    public static final C20048613Pt c;

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "PersonalVideoLocalUrlHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Uu4, X.13Pt] */
    static {
        ?? r1 = new InterfaceC791210Uu4() { // from class: X.13Pt
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                if (!C20048513Ps.b) {
                    C20048513Ps.b = true;
                    C20059413Tx.LIZLLL.execute(new ARunnableS163S0000000_40(9));
                }
            }
        };
        c = r1;
        if (PlayerSettingCenter.isPersonalVideoHookInitOpt().booleanValue()) {
            C20091913cg.LJIJI.LIZJ.LIZIZ(r1);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        if (C20048313Pq.a || !PlayerSettingCenter.getEnableJumpInvalidVideoUrlHook().booleanValue()) {
            return true;
        }
        String str = C1232350i46.LIZ.LIZJ;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        for (String str2 : a) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.playerkit.videoview.urlselector.Output process(com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook.Chain r15) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20048513Ps.process(com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook$Chain):com.ss.android.ugc.playerkit.videoview.urlselector.Output");
    }
}
