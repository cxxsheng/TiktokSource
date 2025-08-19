package Y;

import X.C0M6K;
import X.C15NB;
import X.C1705290uMu;
import X.C1705300uMv;
import X.C1736770vBg;
import X.C1738050vDk;
import X.C1740710vI2;
import X.C1741500vJJ;
import X.C1741800vJn;
import X.C1741810vJo;
import X.C1748590vUk;
import X.C1754140vdh;
import X.C1754170vdk;
import X.C1866710yZG;
import X.C539450Kyy;
import X.C970260bFN;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.common.utils.UExKt;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.interactive.SpecialResourceLoader;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.EmojiBatchAddResponse;
import com.ss.android.ugc.aweme.emoji.model.EmojiCreate;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ReversePullConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.experiment.IMPetAnrOpt;
import com.ss.android.ugc.aweme.im.streak.pet.PetElfCacheLogic;
import com.ss.android.ugc.aweme.im.utils.SenderExpResponse;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ACallableS30S1200000_34 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            default:
                return null;
        }
    }

    public static final Object call$8(ACallableS30S1200000_34 aCallableS30S1200000_34) {
        ((C1748590vUk) aCallableS30S1200000_34.l1).LIZ((C970260bFN) aCallableS30S1200000_34.l2, aCallableS30S1200000_34.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS30S1200000_34 aCallableS30S1200000_34) {
        ((C1748590vUk) aCallableS30S1200000_34.l1).LIZ((C970260bFN) aCallableS30S1200000_34.l2, aCallableS30S1200000_34.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS30S1200000_34 aCallableS30S1200000_34) {
        List<SpecialResources> list = (List) aCallableS30S1200000_34.l1;
        String str = aCallableS30S1200000_34.s0;
        SpecialResourceLoader specialResourceLoader = (SpecialResourceLoader) aCallableS30S1200000_34.l2;
        for (SpecialResources specialResources : list) {
            if (specialResources.canDownload(str)) {
                specialResourceLoader.LIZJ(specialResources, AFLambdaS392S0000000_34.get$arr$(6));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS30S1200000_34 aCallableS30S1200000_34) {
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String str = aCallableS30S1200000_34.s0;
        boolean zLIZ = IMPetAnrOpt.LIZ();
        ALambdaS115S1200000_34 aLambdaS115S1200000_34 = new ALambdaS115S1200000_34(aCallableS30S1200000_34.s0, (C15NB) aCallableS30S1200000_34.l1, (PetElfCacheLogic) aCallableS30S1200000_34.l2, 8);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(str, aLambdaS115S1200000_34, zLIZ);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS30S1200000_34 aCallableS30S1200000_34) {
        for (Message message : (List) aCallableS30S1200000_34.l1) {
            if (C1736770vBg.LJIIJ(message)) {
                C1705290uMu c1705290uMuLIZ = ((C1705300uMv) aCallableS30S1200000_34.l2).LIZ(aCallableS30S1200000_34.s0);
                if (!c1705290uMuLIZ.LIZ.contains(Long.valueOf(message.getMsgId())) && (!C539450Kyy.LIZLLL(message) || !C539450Kyy.LIZJ(message))) {
                    if (!ImUrlParseToVideoSetting.LIZ() || message.getMsgId() != 0) {
                        c1705290uMuLIZ.LIZ.add(Long.valueOf(message.getMsgId()));
                    }
                    c1705290uMuLIZ.LIZLLL.add(message);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS30S1200000_34 aCallableS30S1200000_34) throws NumberFormatException {
        String strValueOf;
        C1738050vDk c1738050vDk = (C1738050vDk) aCallableS30S1200000_34.l1;
        JSONObject jSONObject = (JSONObject) aCallableS30S1200000_34.l2;
        String str = aCallableS30S1200000_34.s0;
        c1738050vDk.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                int i7 = Integer.parseInt(next);
                int iOptInt = jSONObject.optInt(next);
                if (iOptInt > 0) {
                    if (i3 < i7) {
                        i3 = i7;
                    }
                    if (i7 >= 3) {
                        if (i7 < 7) {
                            i6++;
                            i += iOptInt;
                            i4 += iOptInt;
                        } else {
                            i5++;
                        }
                    } else {
                        if (i7 != 0) {
                        }
                        i4 += iOptInt;
                    }
                    if (i7 < 14) {
                        i += iOptInt;
                    } else {
                        i2 += iOptInt;
                    }
                    i4 += iOptInt;
                }
            }
            long j = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZIZ;
            long j2 = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZ;
            int i8 = i + i2;
            if (i8 == 0) {
                i8 = 1;
            }
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, str);
            map.put("emoji_scene", String.valueOf(c1738050vDk.LIZ.getCallerType()));
            float f = i8;
            float f2 = i4;
            map.put("lost_rate", String.valueOf(f / f2));
            float f3 = i2;
            map.put("serious_rate", String.valueOf(f3 / f2));
            map.put("serious_prop", String.valueOf(f3 / f));
            map.put("drop_max", String.valueOf(i3));
            map.put("memory_rate", String.valueOf((j2 - j) / j2));
            double d = c1738050vDk.LIZJ;
            PlatformAbility.LIZIZ.getPerfOpt().LJIIJJI();
            if (d > 60) {
                strValueOf = "60";
            } else {
                strValueOf = String.valueOf(((int) (c1738050vDk.LIZJ * 100)) / 100.0d);
            }
            map.put("ui_fps", strValueOf);
            map.put("drop7", String.valueOf(i5));
            map.put("drop3", String.valueOf(i6));
            C1866710yZG.LJFF("emoji_panel_fps", map);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0vJl] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0Fge] */
    public static final Object call$1(ACallableS30S1200000_34 aCallableS30S1200000_34) throws ExecutionException, InterruptedException {
        ApiException apiException;
        ?? r1;
        SelfEmojiDataRepository selfEmojiDataRepository;
        final List<C1741800vJn> listLIZIZ;
        boolean z;
        C1741810vJo c1741810vJo = new C1741810vJo();
        int errorCode = 0;
        try {
            final List list = (List) aCallableS30S1200000_34.l1;
            selfEmojiDataRepository = SelfEmojiDataRepository.a;
            final List listLIZLLL = SelfEmojiDataRepository.LIZLLL(true);
            final String str = aCallableS30S1200000_34.s0;
            r1 = new Object(list, listLIZLLL, str) { // from class: X.0vJl
                public final List<C1741790vJm> LIZ;
                public final List<Emoji> LIZIZ;
                public final String LIZJ;
                public final List<Emoji> LIZLLL;

                /* JADX WARN: Type inference failed for: r4v2, types: [X.0vJn] */
                /* JADX WARN: Type inference failed for: r4v5, types: [X.0vJn] */
                public final List<C1741800vJn> LIZIZ() {
                    boolean z2;
                    boolean z3;
                    String uri;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start check md5 filter-> sameVideoIdEmojiList.size->");
                    sb.append(((ArrayList) this.LIZLLL).size());
                    sb.append(", cache vid:");
                    sb.append(this.LIZJ);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    List<C1741790vJm> list2 = this.LIZ;
                    ArrayList arrayList = new ArrayList();
                    for (C1741790vJm c1741790vJm : list2) {
                        String str2 = c1741790vJm.LIZ;
                        String str3 = c1741790vJm.LIZJ;
                        String str4 = c1741790vJm.LIZIZ;
                        String str5 = c1741790vJm.LIZLLL;
                        Iterator it = ((ArrayList) this.LIZLLL).iterator();
                        while (it.hasNext()) {
                            Emoji emoji = (Emoji) it.next();
                            if (str5.length() == 0) {
                                break;
                            }
                            if (emoji.sameByMd5(str5)) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (z2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("hasSameEmoji by md5 -> ");
                            sb2.append(str5);
                            IMLog.LIZ(StringBuilderCache.release(sb2));
                        } else {
                            Iterator it2 = ((ArrayList) this.LIZLLL).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Emoji emoji2 = (Emoji) it2.next();
                                    if (str4.length() > 0) {
                                        UrlModel animateUrl = emoji2.getAnimateUrl();
                                        if (animateUrl != null) {
                                            uri = animateUrl.getUri();
                                        } else {
                                            uri = null;
                                        }
                                        if (TextUtils.equals(str4, uri)) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("hasSameEmoji by uri -> ");
                                            sb3.append(str4);
                                            IMLog.LIZ(StringBuilderCache.release(sb3));
                                            break;
                                        }
                                    }
                                } else if (str2.length() == 0) {
                                    EmojiCreate emojiCreateObtain = EmojiCreate.obtain(str3, c1741790vJm.LJFF, c1741790vJm.LJ, c1741790vJm.LJI);
                                    if (emojiCreateObtain != null) {
                                        ?? r4 = new Object() { // from class: X.0vJn

                                            @SerializedName("hash")
                                            public String LIZ;

                                            @SerializedName("animate_uri")
                                            public String LIZIZ;

                                            @SerializedName("static_uri")
                                            public String LIZJ;

                                            @SerializedName("video_id")
                                            public String LIZLLL;

                                            @SerializedName("animate_type")
                                            public String LJ;

                                            @SerializedName("static_type")
                                            public String LJFF;

                                            @SerializedName("width")
                                            public int LJI;

                                            @SerializedName("height")
                                            public int LJII;

                                            @SerializedName("sticker_info_source")
                                            public String LJIIIIZZ = "personal_upload";

                                            public final void LIZ(String str6) {
                                                this.LJ = str6;
                                            }

                                            public final void LIZIZ(String str6) {
                                                this.LIZIZ = str6;
                                            }

                                            public final void LIZJ(String str6) {
                                                this.LIZ = str6;
                                            }

                                            public final void LIZLLL(int i) {
                                                this.LJII = i;
                                            }

                                            public final void LJ(String str6) {
                                                this.LJFF = str6;
                                            }

                                            public final void LJFF(String str6) {
                                                this.LIZJ = str6;
                                            }

                                            public final void LJI(String str6) {
                                                this.LJIIIIZZ = str6;
                                            }

                                            public final void LJII(String str6) {
                                                this.LIZLLL = str6;
                                            }

                                            public final void LJIIIIZZ(int i) {
                                                this.LJI = i;
                                            }
                                        };
                                        r4.LIZJ(str5);
                                        r4.LJIIIIZZ(emojiCreateObtain.getWidth());
                                        r4.LIZLLL(emojiCreateObtain.getHeight());
                                        r4.LIZIZ(c1741790vJm.LIZIZ);
                                        r4.LJFF(c1741790vJm.LIZIZ);
                                        r4.LIZ(emojiCreateObtain.getAnimateType());
                                        r4.LJ(emojiCreateObtain.getStaticType());
                                        r4.LJII(this.LIZJ);
                                        z3 = r4;
                                        if (IMExtensionsKt.isNonNullOrEmpty(c1741790vJm.LJII)) {
                                            r4.LJI(c1741790vJm.LJII);
                                            z3 = r4;
                                        }
                                        arrayList.add(z3);
                                    }
                                } else {
                                    EmojiCreate emojiCreateObtain2 = EmojiCreate.obtain(str2, str3, c1741790vJm.LJ, c1741790vJm.LJFF, c1741790vJm.LJI);
                                    if (emojiCreateObtain2 != null) {
                                        ?? r42 = new Object() { // from class: X.0vJn

                                            @SerializedName("hash")
                                            public String LIZ;

                                            @SerializedName("animate_uri")
                                            public String LIZIZ;

                                            @SerializedName("static_uri")
                                            public String LIZJ;

                                            @SerializedName("video_id")
                                            public String LIZLLL;

                                            @SerializedName("animate_type")
                                            public String LJ;

                                            @SerializedName("static_type")
                                            public String LJFF;

                                            @SerializedName("width")
                                            public int LJI;

                                            @SerializedName("height")
                                            public int LJII;

                                            @SerializedName("sticker_info_source")
                                            public String LJIIIIZZ = "personal_upload";

                                            public final void LIZ(String str6) {
                                                this.LJ = str6;
                                            }

                                            public final void LIZIZ(String str6) {
                                                this.LIZIZ = str6;
                                            }

                                            public final void LIZJ(String str6) {
                                                this.LIZ = str6;
                                            }

                                            public final void LIZLLL(int i) {
                                                this.LJII = i;
                                            }

                                            public final void LJ(String str6) {
                                                this.LJFF = str6;
                                            }

                                            public final void LJFF(String str6) {
                                                this.LIZJ = str6;
                                            }

                                            public final void LJI(String str6) {
                                                this.LJIIIIZZ = str6;
                                            }

                                            public final void LJII(String str6) {
                                                this.LIZLLL = str6;
                                            }

                                            public final void LJIIIIZZ(int i) {
                                                this.LJI = i;
                                            }
                                        };
                                        r42.LIZJ(str5);
                                        r42.LJIIIIZZ(emojiCreateObtain2.getWidth());
                                        r42.LIZLLL(emojiCreateObtain2.getHeight());
                                        r42.LIZIZ(c1741790vJm.LIZIZ);
                                        r42.LJFF(c1741790vJm.LIZIZ);
                                        r42.LIZ(emojiCreateObtain2.getAnimateType());
                                        r42.LJ(emojiCreateObtain2.getStaticType());
                                        r42.LJII(this.LIZJ);
                                        z3 = r42;
                                        if (IMExtensionsKt.isNonNullOrEmpty(c1741790vJm.LJII)) {
                                            r42.LJI(c1741790vJm.LJII);
                                            z3 = r42;
                                        }
                                        arrayList.add(z3);
                                    }
                                }
                            }
                        }
                    }
                    return arrayList;
                }

                public final List<Emoji> LIZ(List<? extends Emoji> successAddEmoji, List<Integer> list2) {
                    String str2;
                    Intrinsics.checkNotNullParameter(successAddEmoji, "successAddEmoji");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (list2 != null) {
                        int i = 0;
                        if (!list2.isEmpty() && list2.size() == successAddEmoji.size()) {
                            for (Object obj : list2) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (((Number) obj).intValue() == 1) {
                                    Emoji emoji = successAddEmoji.get(i);
                                    linkedHashMap.put(Long.valueOf(emoji.getId()), emoji);
                                }
                                i = i2;
                            }
                        }
                    }
                    List<C1741790vJm> list3 = this.LIZ;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10)), 16));
                    for (C1741790vJm c1741790vJm : list3) {
                        Pair pair = new Pair(c1741790vJm.LIZLLL, c1741790vJm.LIZ);
                        linkedHashMap2.put(pair.getFirst(), pair.getSecond());
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Emoji emoji2 : successAddEmoji) {
                        String md5 = emoji2.getMd5();
                        if (md5 != null && (str2 = (String) linkedHashMap2.get(md5)) != null) {
                            if (C1744390vNy.LIZ(str2)) {
                                FileUtils.copyFile(str2, C1734850v8a.LIZLLL(), C1734850v8a.LIZ(emoji2));
                                FileUtils.copyFile(str2, C1734850v8a.LJ(), C1734850v8a.LJFF(emoji2));
                            } else {
                                String strLIZLLL = C1734850v8a.LIZLLL();
                                Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getSelfEmojiLocalFullDir(...)");
                                String strLIZ = C1734850v8a.LIZ(emoji2);
                                Intrinsics.checkNotNullExpressionValue(strLIZ, "getAnimateFileName(...)");
                                C0IF5.LIZ(str2, strLIZLLL, strLIZ);
                                String strLJ = C1734850v8a.LJ();
                                Intrinsics.checkNotNullExpressionValue(strLJ, "getSelfEmojiLocalThumbnailDir(...)");
                                String strLJFF = C1734850v8a.LJFF(emoji2);
                                Intrinsics.checkNotNullExpressionValue(strLJFF, "getStaticFileName(...)");
                                C0IF5.LIZ(str2, strLJ, strLJFF);
                            }
                            arrayList.add(emoji2);
                        }
                    }
                    List<Emoji> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    List<Emoji> list4 = this.LIZIZ;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list4) {
                        if (!linkedHashMap.containsKey(Long.valueOf(((Emoji) obj2).getId()))) {
                            arrayList2.add(obj2);
                        }
                    }
                    mutableList.addAll(arrayList2);
                    return mutableList;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(list, "batchAddEmojiItems");
                    Intrinsics.checkNotNullParameter(listLIZLLL, "cachedEmojiList");
                    this.LIZ = list;
                    this.LIZIZ = listLIZLLL;
                    this.LIZJ = str;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZLLL) {
                        if (Intrinsics.areEqual(((Emoji) obj).getVideoId(), this.LIZJ)) {
                            arrayList.add(obj);
                        }
                    }
                    this.LIZLLL = arrayList;
                }
            };
            listLIZIZ = r1.LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.self.SelfEmojiDataOperationHelper$batchAddEmoji$3", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("batchAddEmoji failed!reason->");
            sb.append(e.getMessage());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            if (e.getCause() instanceof ApiServerException) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("batchAddEmoji failed!ApiServerException->");
                sb2.append(e.getCause());
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                Throwable cause = e.getCause();
                if ((cause instanceof ApiServerException) && (apiException = (ApiException) cause) != null) {
                    errorCode = apiException.getErrorCode();
                }
                c1741810vJo.LJ = errorCode;
            }
        }
        if (((ArrayList) listLIZIZ).isEmpty()) {
            c1741810vJo.LJI = 3;
            return c1741810vJo;
        }
        EmojiBatchAddResponse emojiBatchAddResponse = EmojiApiUtil.LIZ.batchAddSelfEmoji(new Object(listLIZIZ) { // from class: X.0Fge

            @SerializedName("batch_sticker")
            public final List<C1741800vJn> LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("BatchAddEmojiRequestBody:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(listLIZIZ, "stickers");
                this.LIZ = listLIZIZ;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C400690Fge)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C400690Fge) obj).LIZ}, new Object[]{this.LIZ});
            }
        }).get();
        c1741810vJo.LIZJ = emojiBatchAddResponse.status_msg;
        c1741810vJo.LJI = emojiBatchAddResponse.b;
        c1741810vJo.LJII = emojiBatchAddResponse.c;
        c1741810vJo.LIZLLL = emojiBatchAddResponse.status_code;
        List<Emoji> listLJJLIIIJLJLI = emojiBatchAddResponse.LJJLIIIJLJLI();
        if (emojiBatchAddResponse.status_code == 0 && !CollectionUtils.isEmpty(listLJJLIIIJLJLI)) {
            z = true;
        } else {
            z = false;
        }
        c1741810vJo.LIZ = z;
        ((C1741500vJJ) aCallableS30S1200000_34.l2).LIZ();
        if (c1741810vJo.LIZ) {
            ArrayList<Emoji> arrayList = new ArrayList<>();
            c1741810vJo.LJFF = arrayList;
            arrayList.addAll(listLJJLIIIJLJLI);
            Intrinsics.checkNotNull(listLJJLIIIJLJLI);
            List<Emoji> listLIZ = r1.LIZ(listLJJLIIIJLJLI, c1741810vJo.LJII);
            selfEmojiDataRepository.LIZ(5, c1741810vJo.LIZJ, listLJJLIIIJLJLI, true);
            c1741810vJo.LIZIZ = listLIZ;
            return c1741810vJo;
        }
        return c1741810vJo;
    }

    public static final Object call$6(ACallableS30S1200000_34 aCallableS30S1200000_34) throws NumberFormatException {
        String strValueOf;
        C0M6K c0m6k = (C0M6K) aCallableS30S1200000_34.l1;
        JSONObject jSONObject = (JSONObject) aCallableS30S1200000_34.l2;
        String str = aCallableS30S1200000_34.s0;
        c0m6k.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                int i7 = Integer.parseInt(next);
                int iOptInt = jSONObject.optInt(next);
                if (iOptInt > 0) {
                    if (i3 < i7) {
                        i3 = i7;
                    }
                    if (i7 >= 3) {
                        if (i7 < 7) {
                            i6++;
                            i += iOptInt;
                            i4 += iOptInt;
                        } else {
                            i5++;
                        }
                    } else {
                        if (i7 != 0) {
                        }
                        i4 += iOptInt;
                    }
                    if (i7 < 14) {
                        i += iOptInt;
                    } else {
                        i2 += iOptInt;
                    }
                    i4 += iOptInt;
                }
            }
            long j = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZIZ;
            long j2 = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZ;
            int i8 = i + i2;
            if (i8 == 0) {
                i8 = 1;
            }
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, str);
            float f = i8;
            float f2 = i4;
            map.put("lost_rate", String.valueOf(f / f2));
            float f3 = i2;
            map.put("serious_rate", String.valueOf(f3 / f2));
            map.put("serious_prop", String.valueOf(f3 / f));
            map.put("drop_max", String.valueOf(i3));
            map.put("memory_rate", String.valueOf((j2 - j) / j2));
            double d = c0m6k.LIZIZ;
            PlatformAbility.LIZIZ.getPerfOpt().LJIIJJI();
            if (d > 60) {
                strValueOf = "60";
            } else {
                strValueOf = String.valueOf(((int) (c0m6k.LIZIZ * 100)) / 100.0d);
            }
            map.put("ui_fps", strValueOf);
            map.put("drop7", String.valueOf(i5));
            map.put("drop3", String.valueOf(i6));
            C1866710yZG.LJFF("im_album_fps", map);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS30S1200000_34 aCallableS30S1200000_34) {
        List<String> list = C1754140vdh.LIZ;
        List list2 = (List) aCallableS30S1200000_34.l1;
        List list3 = (List) aCallableS30S1200000_34.l2;
        String str = aCallableS30S1200000_34.s0;
        if (C1754140vdh.LJ && !list3.isEmpty() && !list2.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                String str2 = (String) obj;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (C1754140vdh.LIZ((String) obj2, str2) == null) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(Boolean.valueOf(linkedHashSet.add(it.next())));
            }
            if (!linkedHashSet.isEmpty()) {
                List list4 = CollectionsKt___CollectionsKt.toList(linkedHashSet);
                ArrayList arrayList4 = new ArrayList();
                while (true) {
                    int iMin = Math.min(list4.size(), ((C1754170vdk) ReversePullConfigSettings.LIZIZ.getValue()).LIZJ());
                    if (iMin <= 0) {
                        break;
                    }
                    Observable<SenderExpResponse> observableSubscribeOn = CommonNetApiUtil.LIZ.getSenderExpValue(ImApiDyeHelper.LIZ(false), 2, UExKt.LIZLLL(list4.subList(0, iMin)), UExKt.LIZLLL(list2)).subscribeOn(Schedulers.io());
                    Intrinsics.checkNotNull(observableSubscribeOn);
                    arrayList4.add(observableSubscribeOn);
                    if (iMin == list4.size()) {
                        break;
                    }
                    list4 = list4.subList(iMin, list4.size());
                }
                Observable.concatEager(arrayList4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS85S1000000_34(str, 21), 116), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(388), 116));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed A[Catch: Exception -> 0x0108, TRY_LEAVE, TryCatch #0 {Exception -> 0x0108, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x001b, B:8:0x002f, B:9:0x0036, B:12:0x0046, B:15:0x004d, B:17:0x006f, B:19:0x0076, B:21:0x007c, B:28:0x0095, B:30:0x00aa, B:33:0x00c3, B:36:0x00d9, B:38:0x00e7, B:24:0x0085, B:26:0x008f, B:39:0x00ed), top: B:44:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$11(Y.ACallableS30S1200000_34 r9) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS30S1200000_34.call$11(Y.ACallableS30S1200000_34):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS30S1200000_34 r16) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS30S1200000_34.call$2(Y.ACallableS30S1200000_34):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x027d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$5(Y.ACallableS30S1200000_34 r9) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS30S1200000_34.call$5(Y.ACallableS30S1200000_34):java.lang.Object");
    }

    public ACallableS30S1200000_34(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
