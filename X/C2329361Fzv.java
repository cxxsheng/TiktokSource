package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329361Fzv implements InterfaceC2321561FnL {
    public final InterfaceC2329381Fzx LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final C2329371Fzw LIZLLL;
    public AnnieXLynxModel LJ;
    public final AnnieXLynxView LJFF;
    public Map<String, Object> LJI;
    public String LJII;
    public int LJIIIIZZ;

    @Override // X.InterfaceC2321561FnL
    public final View getView() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2321561FnL
    public final String getContainerId() {
        return this.LJFF.getSessionId();
    }

    @Override // X.InterfaceC2321561FnL
    public final void release() {
        TypefaceCache.removeLazyProvider(C2329351Fzu.LIZ);
        this.LJFF.destroy();
    }

    @Override // X.InterfaceC2321561FnL
    public final void updateGlobalProps() {
        this.LJFF.updateGlobalProps(LIZIZ());
        this.LJFF.sendEvent("globalPropsUpdated", null, true);
    }

    public final Map<String, Object> LIZIZ() {
        Object obj;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("screenWidth", Integer.valueOf(C2321321Fmx.LJFF(C1555340qT3.LIZIZ())));
        pairArr[1] = TuplesKt.to("screenHeight", Integer.valueOf(C2321321Fmx.LJFF(C1555340qT3.LIZ())));
        int i = C1G03.LIZ;
        boolean zIsPad = HostServiceUtilsKt.LJIJ().isPad();
        String str = ProfileManager.VERSION;
        if (!zIsPad) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("isPad", obj);
        if (!HostServiceUtilsKt.LJIJ().isFoldDevice()) {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("isFold", str);
        pairArr[4] = TuplesKt.to("foldStatus", Integer.valueOf(C1G03.LIZIZ(this.LIZJ)));
        pairArr[5] = TuplesKt.to("shelfWidth", Integer.valueOf(C2321321Fmx.LJFF(C1G03.LIZ(this.LIZJ))));
        pairArr[6] = TuplesKt.to("shelfHeight", Integer.valueOf(C2321321Fmx.LJFF(C1G03.LIZJ(this.LIZJ))));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // X.InterfaceC2321561FnL
    public void onEvent(String name, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJFF.sendEvent(name, list, false);
    }

    @Override // X.InterfaceC2321561FnL
    public final void LIZ(String str, Map<String, Object> map) {
        if (str != null && str.length() != 0) {
            this.LJI = map;
            if (Intrinsics.areEqual(this.LJII, str)) {
                if (map != null) {
                    System.currentTimeMillis();
                    this.LJFF.updateData(map);
                    return;
                }
                return;
            }
            this.LJIIIIZZ = 1;
            this.LJI = map;
            System.currentTimeMillis();
            AnnieXLynxModel annieXLynxModel = this.LJ;
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            this.LJ = AnnieXLynxModel.copy$default(annieXLynxModel, str, uri, null, null, null, null, null, null, null, false, false, null, null, false, null, 32764, null);
            AnnieXLynxView annieXLynxView = this.LJFF;
            AnnieXLynxModel annieXLynxModel2 = this.LJ;
            C2329371Fzw c2329371Fzw = this.LIZLLL;
            int i = AnnieXLynxView.w;
            annieXLynxView.LJIJ(annieXLynxModel2, null, c2329371Fzw, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Type inference failed for: r3v17, types: [X.1Fzw] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2329361Fzv(X.C2321551FnK r35, java.lang.String r36, android.content.Context r37, int r38) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2329361Fzv.<init>(X.1FnK, java.lang.String, android.content.Context, int):void");
    }
}
