package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329321Fzr implements InterfaceC2321501FnF {
    public static final C2329341Fzt LJIIJ = C2329341Fzt.LIZ;
    public final InterfaceC2329391Fzy LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final boolean LIZLLL;
    public final C2329331Fzs LJ;
    public AnnieXLynxModel LJFF;
    public final AnnieXLynxView LJI;
    public Map<String, Object> LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;

    @Override // X.InterfaceC2321501FnF
    public final View getView() {
        return this.LJI;
    }

    @Override // X.InterfaceC2321501FnF
    public final String getContainerId() {
        return this.LJI.getSessionId();
    }

    @Override // X.InterfaceC2321501FnF
    public final void release() {
        TypefaceCache.removeLazyProvider(LJIIJ);
        this.LJI.destroy();
    }

    @Override // X.InterfaceC2321501FnF
    public final void updateGlobalProps() {
        this.LJI.updateGlobalProps(LIZIZ());
        this.LJI.sendEvent("globalPropsUpdated", null, true);
    }

    public final Map<String, Object> LIZIZ() {
        Object obj;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("screenWidth", Integer.valueOf(C1FZO.LJFF(C0BUG.LIZIZ())));
        pairArr[1] = TuplesKt.to("screenHeight", Integer.valueOf(C1FZO.LJFF(C0BUG.LIZ())));
        int i = C1G04.LIZ;
        boolean zIsPad = IPadCommonServiceDelegate.INSTANCE.isPad();
        String str = ProfileManager.VERSION;
        if (!zIsPad) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("isPad", obj);
        if (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("isFold", str);
        pairArr[4] = TuplesKt.to("foldStatus", Integer.valueOf(C1G04.LIZIZ(this.LIZJ)));
        pairArr[5] = TuplesKt.to("shelfWidth", Integer.valueOf(C1FZO.LJFF(C1G04.LIZ(this.LIZJ))));
        pairArr[6] = TuplesKt.to("shelfHeight", Integer.valueOf(C1FZO.LJFF(C1G04.LIZJ(this.LIZJ))));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // X.InterfaceC2321501FnF
    public void onEvent(String name, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJI.sendEvent(name, list, false);
    }

    @Override // X.InterfaceC2321501FnF
    public final void LIZ(String str, Map<String, Object> map) {
        if (str != null && str.length() != 0) {
            this.LJII = map;
            if (Intrinsics.areEqual(this.LJIIIIZZ, str)) {
                if (map != null) {
                    System.currentTimeMillis();
                    this.LJI.updateData(map);
                    return;
                }
                return;
            }
            this.LJIIIZ = 1;
            this.LJII = map;
            System.currentTimeMillis();
            AnnieXLynxModel annieXLynxModel = this.LJFF;
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            this.LJFF = AnnieXLynxModel.copy$default(annieXLynxModel, str, uri, null, null, null, null, null, null, null, false, false, null, null, false, null, 32764, null);
            AnnieXLynxView annieXLynxView = this.LJI;
            AnnieXLynxModel annieXLynxModel2 = this.LJFF;
            C2329331Fzs c2329331Fzs = this.LJ;
            int i = AnnieXLynxView.w;
            annieXLynxView.LJIJ(annieXLynxModel2, null, c2329331Fzs, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Type inference failed for: r1v33, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v15, types: [X.1Fzs] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2329321Fzr(X.C2321511FnG r35, java.lang.String r36, android.content.Context r37, int r38) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2329321Fzr.<init>(X.1FnG, java.lang.String, android.content.Context, int):void");
    }
}
