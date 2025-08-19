package Y;

import X.C1295430jhq;
import X.C2018907om;
import X.C320170Ca4;
import X.C320180Ca5;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.ad.feed.vibrator.model.VibratorAdModel;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.commercialize.log.RawURLGetter;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public class ACallableS7S2100000_27 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS7S2100000_27 aCallableS7S2100000_27) {
        StoryFeedRepository storyFeedRepository;
        List<Aweme> listLIZLLL;
        User author;
        StoryFeedViewModel storyFeedViewModel = (StoryFeedViewModel) aCallableS7S2100000_27.l2;
        if (!storyFeedViewModel.u) {
            Iterator<Map.Entry<String, Aweme>> it = storyFeedViewModel.f8541m.entrySet().iterator();
            while (it.hasNext()) {
                Aweme value = it.next().getValue();
                if (TextUtils.equals(value.getAuthorUid(), aCallableS7S2100000_27.s0) && (storyFeedRepository = ((StoryFeedViewModel) aCallableS7S2100000_27.l2).j.get(value.getAid())) != null && (listLIZLLL = storyFeedRepository.LIZLLL()) != null) {
                    String str = aCallableS7S2100000_27.s1;
                    for (Aweme aweme : listLIZLLL) {
                        if (aweme != null && (author = aweme.getAuthor()) != null) {
                            author.setRemarkName(str);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$0(ACallableS7S2100000_27 aCallableS7S2100000_27) {
        Object next;
        String[] strArr;
        int i = 0;
        String[] stringArrayJustDisk = ((Keva) VibratorAdModel.LIZJ.getValue()).getStringArrayJustDisk("vibrator_ad_cache", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArrayJustDisk, "getStringArrayJustDisk(...)");
        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArrayJustDisk);
        String str = aCallableS7S2100000_27.s1;
        Iterator it = mutableList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                String str2 = (String) next;
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        String str3 = (String) next;
        if (str3 != null) {
            C320170Ca4 c320170Ca4 = (C320170Ca4) GsonProtectorUtils.fromJson((Gson) VibratorAdModel.LIZIZ.getValue(), str3, C320170Ca4.class);
            Function2 function2 = (Function2) aCallableS7S2100000_27.l2;
            if (function2 != null) {
                function2.invoke(c320170Ca4.LIZ(), aCallableS7S2100000_27.s0);
            }
        } else {
            Task<C320180Ca5> taskFetchVibrationData = VibratorAdModel.LIZ.fetchVibrationData(aCallableS7S2100000_27.s1);
            taskFetchVibrationData.waitForCompletion();
            C320180Ca5 result = taskFetchVibrationData.getResult();
            if (result != null && C2018907om.LIZ(result.LIZIZ(), result.LIZ())) {
                Function2 function22 = (Function2) aCallableS7S2100000_27.l2;
                if (function22 != null) {
                    function22.invoke(result, aCallableS7S2100000_27.s0);
                }
                mutableList.add(0, GsonProtectorUtils.toJson((Gson) VibratorAdModel.LIZIZ.getValue(), new C320170Ca4(aCallableS7S2100000_27.s1, result)));
                if (mutableList.size() >= 10) {
                    strArr = new String[10];
                    do {
                        Object obj = mutableList.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        strArr[i] = obj;
                        i++;
                    } while (i < 10);
                } else {
                    strArr = (String[]) mutableList.toArray(new String[0]);
                }
                ((Keva) VibratorAdModel.LIZJ.getValue()).storeStringArrayJustDisk("vibrator_ad_cache", strArr);
            } else {
                Function2 function23 = (Function2) aCallableS7S2100000_27.l2;
                if (function23 != null) {
                    function23.invoke(null, aCallableS7S2100000_27.s0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS7S2100000_27 aCallableS7S2100000_27) {
        String strSubstring = aCallableS7S2100000_27.s0;
        HashMap map = (HashMap) aCallableS7S2100000_27.l2;
        String str = aCallableS7S2100000_27.s1;
        String str2 = SmartPhoneSDKHelper.LIZ;
        SmartPhoneSDKHelper.SmartPhoneNetworkApi smartPhoneNetworkApi = (SmartPhoneSDKHelper.SmartPhoneNetworkApi) RetrofitUtils.createSsService(str2, SmartPhoneSDKHelper.SmartPhoneNetworkApi.class);
        int iIndexOf = strSubstring.indexOf(str2);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(iIndexOf + str2.length());
        }
        try {
            ArrayList arrayList = new ArrayList();
            String strLIZ = RawURLGetter.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                arrayList.add(new Header("User-Agent", strLIZ));
            }
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
            SsResponse<String> ssResponseExecute = smartPhoneNetworkApi.executePost(strSubstring, arrayList, new JsonParser().parse(str).getAsJsonObject()).execute();
            if (ssResponseExecute.isSuccessful()) {
                return new C1295430jhq(ssResponseExecute.body(), ssResponseExecute.code());
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.sma10", "lam3smaphosdk$3", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0111 A[Catch: all -> 0x0184, TryCatch #2 {all -> 0x0184, blocks: (B:3:0x0010, B:5:0x001f, B:7:0x0025, B:21:0x0095, B:23:0x0111, B:25:0x011b, B:26:0x012b, B:27:0x0133, B:30:0x014c, B:31:0x0158, B:42:0x016f, B:40:0x016b, B:41:0x016e, B:43:0x017e, B:17:0x0083, B:20:0x0090, B:16:0x0079, B:8:0x004e, B:10:0x0057, B:11:0x005b, B:13:0x0061, B:14:0x0070), top: B:52:0x0010, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS7S2100000_27 r14) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS7S2100000_27.call$3(Y.ACallableS7S2100000_27):java.lang.Object");
    }

    public ACallableS7S2100000_27(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
