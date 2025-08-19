package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.model.DYBaseRequest;
import com.ss.android.ugc.aweme.openplatform.model.Share$Request;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.DownloadType;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.PrivateStatus;
import com.ss.android.ugc.aweme.openplatform.share.ShareMobExtKt;
import com.ss.android.ugc.aweme.openplatform.share.ShareSDKFrom;
import com.ss.android.ugc.aweme.openplatform.share.ShareStage;
import com.ss.android.ugc.aweme.openplatform.share.base.ShareFrom;
import com.ss.android.ugc.aweme.openplatform.utils.MediaContentHelper;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LFF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LFF {
    public static final /* synthetic */ int LJJLIIIJILLIZJL = 0;
    public final FragmentActivity LIZ;
    public final Intent LIZIZ;
    public final ShareFrom LIZJ;
    public final long LIZLLL;
    public String LJ;
    public int LJFF;
    public final Lazy LJI;
    public final MutableLiveData<Integer> LJII;
    public final List<Uri> LJIIIIZZ;
    public String LJIIIZ;
    public C0LDH LJIIJ;
    public boolean LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public int LJIJJLI;
    public final C0LGG LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public boolean LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public PoiDetail LJJIIZ;
    public String LJJIIZI;
    public Share$Request LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public Long LJJIJIL;
    public String LJJIJL;
    public C543730LEa LJJIJLIJ;
    public int LJJIL;
    public String LJJIZ;
    public C543700LDx LJJJ;
    public C543710LDy LJJJI;
    public C0LFG LJJJIL;
    public PrivateStatus LJJJJ;
    public DownloadType LJJJJI;
    public C543140LBt LJJJJIZL;
    public String LJJJJJ;
    public String LJJJJJL;
    public String LJJJJL;
    public int LJJJJLI;
    public int LJJJJLL;
    public Integer LJJJJZ;
    public String LJJJJZI;
    public Aweme LJJJLIIL;
    public C0LDZ LJJJLL;
    public boolean LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public final Lazy LJJLI;
    public InterfaceC543840LEl LJJLIIIIJ;
    public Disposable LJJLIIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:208:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:565:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL() {
        /*
            Method dump skipped, instructions count: 2445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LFF.LJIILIIL():boolean");
    }

    public final int LIZIZ() {
        return this.LJFF & 61440;
    }

    public final List<String> LIZ() {
        return (List) this.LJIILIIL.getValue();
    }

    public final Gson LIZJ() {
        Object value = this.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    public final String LIZLLL() {
        return (String) this.LJI.getValue();
    }

    public final List<C0LF9> LJ() {
        return (List) this.LJIIL.getValue();
    }

    public final MetricManager LJFF() {
        return (MetricManager) this.LJJLI.getValue();
    }

    public final C0LEP LJI() {
        return (C0LEP) this.LJIJI.getValue();
    }

    public final ShareContext LJII() {
        return (ShareContext) this.LJIJ.getValue();
    }

    public final C0LDA LJIIIIZZ() {
        return (C0LDA) this.LJJ.getValue();
    }

    public final ShareSDKFrom LJIIIZ() {
        return (ShareSDKFrom) this.LJIJJ.getValue();
    }

    public final String LJIIJ() {
        return (String) this.LJJI.getValue();
    }

    public final boolean LJIILJJIL() {
        if ((this.LJIJJLI & 15) == 2) {
            return true;
        }
        int i = this.LJFF & 255;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        int i2 = 0;
                        for (Uri uri : this.LJIIIIZZ) {
                            Lazy<MediaContentHelper> lazy = MediaContentHelper.LIZJ;
                            if (C543820LEj.LIZ().LIZJ(this.LIZ, uri)) {
                                i2 |= 2;
                            } else {
                                if (!C543820LEj.LIZ().LIZIZ(this.LIZ, uri)) {
                                    return false;
                                }
                                i2 |= 1;
                            }
                        }
                        this.LJFF |= i2;
                    } else {
                        return StringUtilsKt.isNonNullOrEmpty(this.LJJJJZI);
                    }
                } else {
                    if (!StringsKt__StringsKt.isBlank(this.LJIIIZ)) {
                        return true;
                    }
                    return false;
                }
            } else {
                for (Uri uri2 : this.LJIIIIZZ) {
                    Lazy<MediaContentHelper> lazy2 = MediaContentHelper.LIZJ;
                    if (!C543820LEj.LIZ().LIZJ(this.LIZ, uri2)) {
                        return false;
                    }
                }
            }
        } else {
            for (Uri uri3 : this.LJIIIIZZ) {
                Lazy<MediaContentHelper> lazy3 = MediaContentHelper.LIZJ;
                if (!C543820LEj.LIZ().LIZIZ(this.LIZ, uri3)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final String toString() {
        String str;
        String str2;
        String strName;
        String strName2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("local_share_id=");
        sb.append(LIZLLL());
        sb.append("\n");
        sb.append("client_key=");
        sb.append(this.LJ);
        sb.append("\n");
        sb.append("share_sdk_from=");
        sb.append(LJIIIZ());
        sb.append("\n");
        sb.append("from_type=");
        sb.append(LIZIZ());
        sb.append("\n");
        sb.append("to_share_type=");
        sb.append(this.LJIJJLI & 15);
        sb.append("\n");
        sb.append("media_type=");
        sb.append(this.LJFF & 255);
        sb.append("\n");
        sb.append("file_path=");
        sb.append(this.LJIIIIZZ);
        sb.append("\n");
        sb.append("aweme_id=");
        sb.append(this.LJJJJZI);
        sb.append("\n");
        sb.append("music_id=");
        sb.append(this.LJIIIZ);
        sb.append("\n");
        sb.append("shoot_way=");
        sb.append(LJIIJ());
        sb.append("\n");
        sb.append("share_way=");
        sb.append((String) this.LJIILJJIL.getValue());
        sb.append("\n");
        sb.append("is_image_album=");
        sb.append(((Boolean) this.LJIILL.getValue()).booleanValue());
        sb.append("\n");
        sb.append("music_origin=");
        sb.append((String) this.LJJIJIIJI.getValue());
        sb.append("\n");
        sb.append("micro_app_info=");
        ShareContext shareContextLJII = LJII();
        String str3 = "";
        if (shareContextLJII == null || (str = shareContextLJII.mMicroAppInfo) == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\n");
        sb.append("agent_client_key");
        sb.append(this.LJJIJL);
        sb.append("\n");
        sb.append("micro_app_task_id");
        sb.append(this.LJJIJIL);
        sb.append("\n");
        sb.append("anchor_info=");
        ShareContext shareContextLJII2 = LJII();
        if (shareContextLJII2 == null || (str2 = shareContextLJII2.mAnchorInfo) == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\n");
        sb.append("poi_id=");
        sb.append(this.LJJIIJZLJL);
        sb.append("\n");
        sb.append("stickers=");
        Object obj = this.LJJJI;
        if (obj == null) {
            obj = "";
        }
        sb.append(obj);
        sb.append("\n");
        sb.append("titles=");
        Object obj2 = this.LJJJ;
        if (obj2 == null) {
            obj2 = "";
        }
        sb.append(obj2);
        sb.append("\n");
        sb.append("music_param=");
        Object obj3 = this.LJJJIL;
        if (obj3 == null) {
            obj3 = "";
        }
        sb.append(obj3);
        sb.append("\n");
        sb.append("private_status");
        sb.append("=");
        PrivateStatus privateStatus = this.LJJJJ;
        if (privateStatus == null || (strName = privateStatus.name()) == null) {
            strName = "";
        }
        sb.append(strName);
        sb.append("\n");
        sb.append("download_type");
        sb.append("=");
        DownloadType downloadType = this.LJJJJI;
        if (downloadType == null || (strName2 = downloadType.name()) == null) {
            strName2 = "";
        }
        sb.append(strName2);
        sb.append("\n");
        sb.append("cover_path");
        sb.append("=");
        String str4 = this.LJJJZ;
        if (str4 != null) {
            str3 = str4;
        }
        sb.append(str3);
        sb.append("\n");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        return strRelease;
    }

    public final void LJIIL(Bundle bundle) {
        Bundle bundle2;
        if (bundle == null) {
            return;
        }
        Share$Request share$Request = this.LJJIJ;
        boolean z = false;
        if (share$Request != null && (bundle2 = ((DYBaseRequest) share$Request).extras) != null) {
            z = bundle2.getBoolean("need_callback_item_id", false);
        }
        this.LJJJLZIJ = z;
        if (bundle.containsKey("cover_path")) {
            this.LJJJZ = bundle.getString("cover_path");
        }
    }

    public static Triple LJIIJJI(String str) {
        MatchGroupCollection groups;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        String value;
        String value2;
        String value3;
        MatchResult matchResultMatchEntire = new Regex("(\\d+)\\.(\\d+)\\.(\\d+)").matchEntire(str);
        if (matchResultMatchEntire == null || (groups = matchResultMatchEntire.getGroups()) == null) {
            return null;
        }
        MatchGroup matchGroup = groups.get(1);
        if (matchGroup != null && (value3 = matchGroup.getValue()) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value3);
        } else {
            intOrNull = null;
        }
        MatchGroup matchGroup2 = groups.get(2);
        if (matchGroup2 != null && (value2 = matchGroup2.getValue()) != null) {
            intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(value2);
        } else {
            intOrNull2 = null;
        }
        MatchGroup matchGroup3 = groups.get(3);
        if (matchGroup3 != null && (value = matchGroup3.getValue()) != null) {
            intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(value);
        } else {
            intOrNull3 = null;
        }
        if (intOrNull == null || intOrNull2 == null || intOrNull3 == null) {
            return null;
        }
        return new Triple(intOrNull, intOrNull2, intOrNull3);
    }

    public final void LJIILL(C0LFH c0lfh) {
        this.LJJJ = c0lfh.LIZIZ;
        this.LJJJI = c0lfh.LIZ;
        this.LJJJIL = c0lfh.LIZJ;
        String str = c0lfh.LJII;
        if (str != null && StringUtilsKt.isNonNullOrEmpty(str)) {
            this.LJJIIJZLJL = str;
        }
        this.LJJJJJL = c0lfh.LIZLLL;
        this.LJJJJL = c0lfh.LJ;
        this.LJJJJLI = c0lfh.LJFF;
        this.LJJJJLL = c0lfh.LJI;
        Float f = c0lfh.LJIIIIZZ;
        if (f != null) {
            f.floatValue();
        }
        this.LJJJJ = c0lfh.LJIIIZ;
        this.LJJJJI = c0lfh.LJIIJ;
        this.LJJJJZ = Integer.valueOf(c0lfh.LJIIJJI);
        this.LJJJLL = c0lfh.LJIIL;
        this.LJJJJIZL = c0lfh.LJIILIIL;
    }

    public final void LJIILLIIL(ShareStage stage, int i) {
        int start;
        int iIntValue;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (stage.getStart() >= 0 && stage.getEnd() <= 100 && (start = stage.getStart() + ((i * (stage.getEnd() - stage.getStart())) / 100)) <= stage.getEnd() && start >= stage.getStart()) {
            Integer value = this.LJII.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            if (start < iIntValue) {
                return;
            }
            this.LJII.postValue(Integer.valueOf(start));
        }
    }

    public C0LFF(FragmentActivity activity, Intent intent, ShareFrom shareFrom, long j, boolean z, int i) {
        Bundle shareRequestBundle;
        String strValueOf;
        C0LI7 c0li7;
        shareFrom = (i & 4) != 0 ? ShareFrom.SDK : shareFrom;
        j = (i & 8) != 0 ? System.currentTimeMillis() : j;
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(shareFrom, "shareFrom");
        this.LIZ = activity;
        this.LIZIZ = intent;
        this.LIZJ = shareFrom;
        this.LIZLLL = j;
        this.LJ = intent.getStringExtra("_aweme_open_sdk_params_client_key");
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(239));
        this.LJII = new MutableLiveData<>();
        ArrayList arrayList = new ArrayList();
        this.LJIIIIZZ = arrayList;
        this.LJIIIZ = "";
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS309S0000000_12.get$arr$(345));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(781));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 247));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, ReportExperiment.MASK_REPORT));
        this.LJIILL = lazy;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 249));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(344));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 244));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 243));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 246));
        C0LGG c0lgg = new C0LGG();
        this.LJIL = c0lgg;
        this.LJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 245));
        this.LJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 248));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 242));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 239));
        this.LJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 241));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Intent extra=");
        sb.append(intent.getExtras());
        C535900KtF.LJ("SHARE_ShareData", StringBuilderCache.release(sb));
        LJIILIIL();
        if (this.LJJIJ == null) {
            this.LJJIJ = C544440LGt.LIZ(intent.getExtras());
        }
        Share$Request share$Request = this.LJJIJ;
        c0lgg.LJIILIIL((share$Request == null || (c0li7 = share$Request.openExtraData) == null) ? new C0LI7() : c0li7);
        ShareContext shareContextLJII = LJII();
        if (shareContextLJII != null) {
            shareContextLJII.setImageAlbum(((Boolean) lazy.getValue()).booleanValue());
            shareContextLJII.setShareMobType(this.LJFF);
            shareContextLJII.shareExtensionType = this.LJIJJLI;
            c0lgg.LJIIZILJ(this.LJJJJZI);
            c0lgg.LJIILLIIL();
            shareContextLJII.openShareExtra = c0lgg.LJIJ();
            ShareMobExtKt.LIZLLL(shareContextLJII, c0lgg);
            int i2 = this.LJFF & 255;
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                if (i2 != 4 && i2 != 5 && i2 != 7) {
                    strValueOf = "0";
                } else {
                    strValueOf = ProfileManager.VERSION;
                }
            } else {
                strValueOf = String.valueOf(arrayList.size());
            }
            ShareMobExtKt.LIZJ(shareContextLJII, "media_content_count", strValueOf);
            ShareMobExtKt.LIZJ(shareContextLJII, "shoot_way", LJIIJ());
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shareData=");
            sb2.append(this);
            C535900KtF.LJ("SHARE_ShareData", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("shareContext=");
            ShareContext shareContextLJII2 = LJII();
            if (shareContextLJII2 != null) {
                shareRequestBundle = shareContextLJII2.getShareRequestBundle();
            } else {
                shareRequestBundle = null;
            }
            sb3.append(shareRequestBundle);
            C535900KtF.LJ("SHARE_ShareData", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("share_settings=");
            sb4.append(GsonProtectorUtils.toJson(LIZJ(), C0LEE.LIZJ()));
            C535900KtF.LJ("SHARE_ShareData", StringBuilderCache.release(sb4));
        }
    }
}
