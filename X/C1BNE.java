package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.api.tab.bottom.HomeTabIconUrlAdapter;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(HomeTabIconUrlAdapter.class)
/* renamed from: X.1BNE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNE {

    @SerializedName("selected_light")
    public final String LIZ;

    @SerializedName("selected_dark")
    public final String LIZIZ;

    @SerializedName("unselected_light")
    public final String LIZJ;

    @SerializedName("unselected_dark")
    public final String LIZLLL;
    public Drawable LJ;
    public Drawable LJFF;
    public Drawable LJI;
    public Drawable LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BNE)) {
            return false;
        }
        C1BNE c1bne = (C1BNE) obj;
        return Intrinsics.areEqual(this.LIZ, c1bne.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bne.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bne.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1bne.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeTabIconUrl(selectedLight=");
        sb.append(this.LIZ);
        sb.append(", selectedDark=");
        sb.append(this.LIZIZ);
        sb.append(", unselectedLight=");
        sb.append(this.LIZJ);
        sb.append(", unselectedDark=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BNE() {
        this(null, null, null, null);
    }

    public final boolean LIZIZ() {
        if (!LIZJ() || this.LJFF == null || this.LJ == null || this.LJII == null || this.LJI == null) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        String str;
        String str2;
        String str3;
        String str4 = this.LIZ;
        if (str4 == null || str4.length() == 0 || (str = this.LIZIZ) == null || str.length() == 0 || (str2 = this.LIZJ) == null || str2.length() == 0 || (str3 = this.LIZLLL) == null || str3.length() == 0) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        List<String> listListOf;
        if (!LIZJ()) {
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preDownLoadIconPic url isInValid: ");
            sb.append(this);
            c806920VeJ.LIZLLL("HomeTabIconUrl", StringBuilderCache.release(sb));
            return;
        }
        if (LIZIZ()) {
            C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preDownLoadIconPic isIconResReady = true: ");
            sb2.append(this);
            c806920VeJ2.LIZLLL("HomeTabIconUrl", StringBuilderCache.release(sb2));
            return;
        }
        C806920VeJ c806920VeJ3 = C806920VeJ.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("preDownLoadIconPic start ");
        sb3.append(this);
        String strRelease = StringBuilderCache.release(sb3);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c806920VeJ3.getClass();
            PLog.LJFF("HomeTabIconUrl", strRelease);
        }
        if (!LIZJ()) {
            listListOf = CollectionsKt__CollectionsKt.emptyList();
        } else {
            String str = this.LIZ;
            Intrinsics.checkNotNull(str);
            String str2 = this.LIZIZ;
            Intrinsics.checkNotNull(str2);
            String str3 = this.LIZJ;
            Intrinsics.checkNotNull(str3);
            String str4 = this.LIZLLL;
            Intrinsics.checkNotNull(str4);
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str, str2, str3, str4});
        }
        for (final String str5 : listListOf) {
            if (Lighten.LIZ().LJI(Uri.parse(str5), "hp_bottom_tab_icon_cache")) {
                C806920VeJ c806920VeJ4 = C806920VeJ.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("preDownLoadIconPic isCacheExist = true, ");
                sb4.append(str5);
                String strRelease2 = StringBuilderCache.release(sb4);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c806920VeJ4.getClass();
                    PLog.LJFF("HomeTabIconUrl", strRelease2);
                }
                LIZ(str5);
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str5);
                lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
                lightenImageRequestBuilderLoad.callerId("hp_bottom_tab_icon");
                lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                lightenImageRequestBuilderLoad.LJJJJI = "hp_bottom_tab_icon_cache";
                lightenImageRequestBuilderLoad.LJJJLIIL = true;
                lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.1BNF
                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onProgress(float f) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onCanceled() {
                        C806920VeJ c806920VeJ5 = C806920VeJ.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("preDownLoadIconPic onCanceled ");
                        sb5.append(str5);
                        String strRelease3 = StringBuilderCache.release(sb5);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c806920VeJ5.getClass();
                            PLog.LJFF("HomeTabIconUrl", strRelease3);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onCompleted(File file) {
                        C806920VeJ c806920VeJ5 = C806920VeJ.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("preDownLoadIconPic onCompleted ");
                        sb5.append(str5);
                        String strRelease3 = StringBuilderCache.release(sb5);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c806920VeJ5.getClass();
                            PLog.LJFF("HomeTabIconUrl", strRelease3);
                        }
                        this.LIZ(str5);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onFailed(Throwable th) {
                        C806920VeJ c806920VeJ5 = C806920VeJ.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("preDownLoadIconPic onFailed ");
                        sb5.append(str5);
                        String msg = StringBuilderCache.release(sb5);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c806920VeJ5.getClass();
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }
                    }
                });
            }
        }
    }

    public final void LIZ(String str) {
        Object objCreateFailure;
        if (!LIZJ()) {
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            String str2 = "initIconResDrawable getIconResUrl isValid = false: " + str;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c806920VeJ.getClass();
                PLog.LJFF("HomeTabIconUrl", str2);
                return;
            }
            return;
        }
        if (LIZIZ()) {
            C806920VeJ.LIZIZ.LIZLLL("HomeTabIconUrl", "initIconResDrawable isIconResReady = true: " + str);
            return;
        }
        Uri uri = Uri.parse(str);
        if (!Lighten.LIZ().LJI(uri, "hp_bottom_tab_icon_cache")) {
            C806920VeJ.LIZIZ.LIZLLL("HomeTabIconUrl", "initIconResDrawable hasCachedFile = false: " + str);
            return;
        }
        File fileLIZIZ = Lighten.LIZ().LIZIZ(uri, "hp_bottom_tab_icon_cache");
        C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
        String str3 = "initIconResDrawable file exists: " + fileLIZIZ.exists() + ", filePath: " + fileLIZIZ.getAbsolutePath() + ": " + str;
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c806920VeJ2.getClass();
            PLog.LJFF("HomeTabIconUrl", str3);
        }
        if (fileLIZIZ.exists()) {
            try {
                Drawable drawableCreateFromPath = Drawable.createFromPath(fileLIZIZ.getAbsolutePath());
                c806920VeJ2.LIZLLL("HomeTabIconUrl", "initIconResDrawable createFromPath " + drawableCreateFromPath + ", " + str);
                LJ(drawableCreateFromPath, str);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.api.tab.bot.HomeTabIconUrl", "initIconResDrawable", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                C806920VeJ c806920VeJ3 = C806920VeJ.LIZIZ;
                String msg = "initIconResDrawable createFromPath failed: " + str;
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c806920VeJ3.getClass();
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }
            }
        }
    }

    public final void LJ(Drawable drawable, String str) {
        if (drawable == null) {
            return;
        }
        if (Intrinsics.areEqual(str, this.LIZIZ) && this.LJFF == null) {
            this.LJFF = drawable;
            return;
        }
        if (Intrinsics.areEqual(str, this.LIZ) && this.LJ == null) {
            this.LJ = drawable;
            return;
        }
        if (Intrinsics.areEqual(str, this.LIZLLL) && this.LJII == null) {
            this.LJII = drawable;
        } else {
            if (!Intrinsics.areEqual(str, this.LIZJ) || this.LJI != null) {
                return;
            }
            this.LJI = drawable;
        }
    }

    public C1BNE(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
