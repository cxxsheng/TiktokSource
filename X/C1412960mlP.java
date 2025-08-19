package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GetInstalledAppInfoResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.change.DdlTimeType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412960mlP extends AbstractC1412950mlO<C1412970mlQ, GetInstalledAppInfoResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) {
        final C1412970mlQ params = (C1412970mlQ) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final List<String> listLIZIZ = params.LIZIZ();
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0wcM
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v2, types: [X.0wcN, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r6v0, types: [X.0wcO] */
                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue;
                    String string;
                    CharSequence charSequenceLoadLabel;
                    Context context2 = context.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    List<String> list = listLIZIZ;
                    Integer numLIZ = params.LIZ();
                    if (numLIZ != null) {
                        iIntValue = numLIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    C1791740wcL c1791740wcL = new C1791740wcL(context2, list, iIntValue);
                    C1412960mlP c1412960mlP = this;
                    GetInstalledAppInfoResultModel getInstalledAppInfoResultModel = new GetInstalledAppInfoResultModel();
                    getInstalledAppInfoResultModel.LIZ(GetInstalledAppInfoResultModel.Code.Success);
                    ?? r6 = new Object() { // from class: X.0wcO

                        @SerializedName("packageInfos")
                        public List<C1791760wcN> LIZ;

                        public final void LIZ(List<C1791760wcN> list2) {
                            this.LIZ = list2;
                        }
                    };
                    List<String> list2 = c1791740wcL.LIZIZ;
                    ArrayList arrayList = new ArrayList();
                    for (String str : list2) {
                        Context context3 = c1791740wcL.LIZ;
                        int i = c1791740wcL.LIZJ;
                        Drawable drawableLoadIcon = null;
                        try {
                            PackageManager packageManager = context3.getPackageManager();
                            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0);
                            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                                ?? r1 = new Object() { // from class: X.0wcN

                                    @SerializedName("packageName")
                                    public String LIZ;

                                    @SerializedName("appName")
                                    public String LIZIZ;

                                    @SerializedName(AwarenessInBean.VERSION_NAME)
                                    public String LIZJ;

                                    @SerializedName(DdlTimeType.versionCode)
                                    public String LIZLLL;

                                    @SerializedName("installTime")
                                    public String LJ;

                                    @SerializedName("icon")
                                    public String LJFF;

                                    @SerializedName("updateTime")
                                    public String LJI;

                                    public final void LIZ(String str2) {
                                        this.LIZIZ = str2;
                                    }

                                    public final void LIZIZ(String str2) {
                                        this.LJFF = str2;
                                    }

                                    public final void LIZJ(String str2) {
                                        this.LJ = str2;
                                    }

                                    public final void LIZLLL(String str2) {
                                        this.LIZ = str2;
                                    }

                                    public final void LJ(String str2) {
                                        this.LJI = str2;
                                    }

                                    public final void LJFF(String str2) {
                                        this.LIZLLL = str2;
                                    }

                                    public final void LJI(String str2) {
                                        this.LIZJ = str2;
                                    }
                                };
                                r1.LIZLLL(str);
                                ApplicationInfo applicationInfo = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo;
                                if (applicationInfo != null && (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) != null) {
                                    string = charSequenceLoadLabel.toString();
                                } else {
                                    string = null;
                                }
                                r1.LIZ(string);
                                r1.LIZJ(String.valueOf(C1791740wcL.LIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo)));
                                r1.LJ(String.valueOf(C1791740wcL.LIZIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo)));
                                r1.LJFF(String.valueOf(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode));
                                r1.LJI(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                                int i2 = c1791740wcL.LIZLLL + 1;
                                c1791740wcL.LIZLLL = i2;
                                if (i2 <= i) {
                                    ApplicationInfo applicationInfo2 = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo;
                                    if (applicationInfo2 != null) {
                                        drawableLoadIcon = applicationInfo2.loadIcon(packageManager);
                                    }
                                    r1.LIZIZ(C1791740wcL.LIZJ(drawableLoadIcon));
                                }
                                arrayList.add(r1);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.get10", "gpaci", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    r6.LIZ(arrayList);
                    getInstalledAppInfoResultModel.LIZIZ(r6);
                    c1412960mlP.finishWithResult(getInstalledAppInfoResultModel);
                }
            });
        } else {
            finishWithFailure(new Throwable("packages isEmpty"));
        }
    }
}
