package X;

import android.content.Context;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.util.ToolUtils;
import java.util.ArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249390iVa {
    @JvmStatic
    public static final void LIZ(Context context) {
        int iLIZJ;
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1249440iVf.LIZIZ(context)) {
            C1249440iVf.LIZ(context);
            iLIZJ = C1249440iVf.LIZJ;
        } else {
            iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(2, "helios_fast_skip_opt", "com/ss/android/ugc/aweme/experiment/HeliosFastSkipOpt", "default");
        }
        if (iLIZJ != 1) {
            if (iLIZJ == 2) {
                HeliosOptimize.addFilter(104503, new HeliosOptimize.Filter() { // from class: X.0iOX
                    @Override // com.bytedance.helios.statichook.api.HeliosOptimize.Filter
                    public final boolean shouldSkip(int i, Object obj) {
                        return true;
                    }

                    @Override // com.bytedance.helios.statichook.api.HeliosOptimize.Filter
                    public final boolean shouldSkip(int i, Object obj, Object[] objArr) {
                        return HeliosOptimize.Filter.DefaultImpls.shouldSkip(this, i, obj, objArr);
                    }
                });
            }
        } else {
            final ArrayList arrayList = new ArrayList();
            arrayList.add(new C1249420iVd(0, "downloader.db"));
            arrayList.add(new C1249420iVd(0, "bytebench_db"));
            arrayList.add(new C1249420iVd(1, "deviceinfo_stats"));
            arrayList.add(new C1249420iVd(2, "_im.db"));
            arrayList.add(new C1249420iVd(1, "encrypted_"));
            arrayList.add(new C1249420iVd(1, "db_notice_"));
            arrayList.add(new C1249420iVd(1, "aweme_database_"));
            arrayList.add(new C1249420iVd(1, "encrypted_im_biz_"));
            arrayList.add(new C1249420iVd(1, "incentive_chat_"));
            arrayList.add(new C1249420iVd(1, "im_data_sync_"));
            arrayList.add(new C1249420iVd(1, "im_database_"));
            HeliosOptimize.addFilter(104503, new AbstractC1249410iVc(arrayList) { // from class: X.0iVb
            });
        }
        if (C1249440iVf.LIZIZ(context)) {
            C1249440iVf.LIZ(context);
            zLIZ = C1249440iVf.LIZLLL;
        } else {
            zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("helios_application_info_opt", "com/ss/android/ugc/aweme/experiment/HeliosApplicationInfoOpt", "default", false);
        }
        if (zLIZ) {
            final String curProcessName = ToolUtils.getCurProcessName(ApplicationHolder.getApplication());
            HeliosOptimize.addFilter(101313, new HeliosOptimize.Filter() { // from class: X.0iOd
                @Override // com.bytedance.helios.statichook.api.HeliosOptimize.Filter
                public final boolean shouldSkip(int i, Object obj) {
                    return HeliosOptimize.Filter.DefaultImpls.shouldSkip(this, i, obj);
                }

                @Override // com.bytedance.helios.statichook.api.HeliosOptimize.Filter
                public final boolean shouldSkip(int i, Object obj, Object[] objArr) {
                    Object orNull;
                    if (objArr != null) {
                        orNull = ArraysKt___ArraysKt.getOrNull(objArr, 0);
                    } else {
                        orNull = null;
                    }
                    return Intrinsics.areEqual(orNull, curProcessName);
                }
            });
            HeliosOptimize.addFilter(101312, new HeliosOptimize.Filter() { // from class: X.0iOe
                @Override // com.bytedance.helios.statichook.api.HeliosOptimize.Filter
                public final boolean shouldSkip(int i, Object obj) {
                    return HeliosOptimize.Filter.DefaultImpls.shouldSkip(this, i, obj);
                }

                @Override // com.bytedance.helios.statichook.api.HeliosOptimize.Filter
                public final boolean shouldSkip(int i, Object obj, Object[] objArr) {
                    Object orNull;
                    if (objArr != null) {
                        orNull = ArraysKt___ArraysKt.getOrNull(objArr, 0);
                    } else {
                        orNull = null;
                    }
                    return Intrinsics.areEqual(orNull, curProcessName);
                }
            });
        }
    }
}
