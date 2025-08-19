package X;

import Y.ACallableS30S1200000_34;
import Y.AConsumerS121S0100000_34;
import Y.AContinuationS61S0110000_34;
import Y.AContinuationS679S0100000_34;
import Y.AContinuationS69S1200000_34;
import android.content.Context;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataOperationHelper;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiIsCollectedOpt;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.EmojiCreate;
import com.ss.android.ugc.aweme.emoji.model.EmojiResponse;
import com.ss.android.ugc.aweme.emoji.service.SelfEmojiServiceImpl$getExistedEmoji$1;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0vJH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741480vJH implements C0MYA {
    public static final C1741480vJH LIZ = new C1741480vJH();

    public final boolean LJIIIIZZ() {
        return SelfEmojiDataRepository.a.LJII();
    }

    public final List<Emoji> LJIIJ() {
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        return SelfEmojiDataRepository.LIZLLL(true);
    }

    public final void LJIJ() {
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        SelfEmojiDataRepository.LJIIIZ();
    }

    public final boolean LJIILL() {
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        if (SelfEmojiDataRepository.k == 1) {
            return true;
        }
        return false;
    }

    public final void LJFF(final long j) {
        SelfEmojiDataOperationHelper.LIZ(new Runnable() { // from class: X.0vJM
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "ttlive_vs_comments";

            @Override // java.lang.Runnable
            public final void run() {
                EmojiApi emojiApi = EmojiApiUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(j);
                sb.append(']');
                Observable<EmojiResponse> observableRxCollectEmoji = emojiApi.rxCollectEmoji(1, StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(observableRxCollectEmoji, "rxCollectEmoji(...)");
                String str = this.b;
                if (str == null) {
                    str = "";
                }
                SelfEmojiDataOperationHelper.LJII(observableRxCollectEmoji, str, false, new HashMap());
            }
        });
    }

    public final boolean LJIILIIL(Emoji emoji) {
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        return SelfEmojiDataRepository.f9692m.contains(emoji);
    }

    public static boolean LJIILLIIL(EmojiChooseParams emojiChooseParams) {
        boolean zBooleanValue;
        EmojiExtParams emojiExtParams;
        Boolean boolIsGroupChat;
        if (emojiChooseParams != null && (emojiExtParams = emojiChooseParams.extParams) != null && (boolIsGroupChat = emojiExtParams.isGroupChat()) != null) {
            zBooleanValue = boolIsGroupChat.booleanValue();
        } else {
            zBooleanValue = false;
        }
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        if (SelfEmojiDataRepository.k != 1 || !zBooleanValue) {
            return false;
        }
        return true;
    }

    @Override // X.C0MYA
    public final void LIZIZ(InterfaceC1741560vJP observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        ArrayList arrayList = (ArrayList) SelfEmojiDataRepository.h;
        if (!arrayList.contains(observer)) {
            arrayList.add(observer);
        }
    }

    @Override // X.C0MYA
    public final void LIZ(InterfaceC1741560vJP observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        List<InterfaceC1741560vJP> list = SelfEmojiDataRepository.h;
        TypeIntrinsics.asMutableCollection(list).remove(observer);
        if (((ArrayList) list).isEmpty()) {
            IMLog.i("SelfEmojiDataRepository", "EmoticonSourceManager 收藏表情数据清理");
            SelfEmojiDataRepository.e = false;
            SelfEmojiDataRepository.f9692m.clear();
        }
    }

    public final boolean LJII(Emoji... emojis) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        Emoji[] emojis2 = (Emoji[]) Arrays.copyOf(emojis, emojis.length);
        Intrinsics.checkNotNullParameter(emojis2, "emojis");
        Context contextLJFF = SelfEmojiDataOperationHelper.LJFF();
        IMLog.i("deleteEmoji start");
        if (!NetworkUtils.isNetworkAvailable(contextLJFF)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLJFF, contextLJFF.getString(R.string.__res_0x7f112af5), null, null, 0, false, null, false, 252, null);
        } else {
            String strLJ = SelfEmojiDataOperationHelper.LJ((Emoji[]) Arrays.copyOf(emojis2, emojis2.length));
            if (!TextUtils.isEmpty(strLJ)) {
                EmojiApi emojiApi = EmojiApiUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(strLJ);
                sb.append(']');
                emojiApi.collectEmoji(0, StringBuilderCache.release(sb)).continueWith((Continuation<EmojiResponse, TContinuationResult>) new Continuation() { // from class: X.0vJK
                    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
                    @Override // bolts.Continuation
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object then(bolts.Task r7) {
                        /*
                            r6 = this;
                            if (r7 == 0) goto L40
                            boolean r0 = r7.isCompleted()
                            if (r0 == 0) goto L40
                            java.lang.Object r1 = r7.getResult()
                            com.ss.android.ugc.aweme.emoji.model.EmojiResponse r1 = (com.ss.android.ugc.aweme.emoji.model.EmojiResponse) r1
                        Le:
                            X.0vJp r5 = new X.0vJp
                            r5.<init>()
                            if (r1 == 0) goto L3d
                            java.util.List r4 = r1.LJJLIIIJLJLI()
                            java.lang.String r0 = r1.status_msg
                            r5.LIZJ = r0
                            int r0 = r1.status_code
                            if (r0 != 0) goto L3e
                            if (r4 == 0) goto L3e
                            boolean r0 = r4.isEmpty()
                            r1 = 1
                            r0 = r0 ^ 1
                            if (r0 == 0) goto L3e
                        L2c:
                            r5.LIZ = r1
                            if (r1 == 0) goto L3d
                            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository r3 = com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.a
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                            boolean r2 = r5.LIZ
                            java.lang.String r1 = r5.LIZJ
                            r0 = 3
                            r3.LIZ(r0, r1, r4, r2)
                        L3d:
                            return r5
                        L3e:
                            r1 = 0
                            goto L2c
                        L40:
                            r1 = 0
                            goto Le
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1741510vJK.then(bolts.Task):java.lang.Object");
                    }
                }, Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS679S0100000_34(contextLJFF, 11), Task.UI_THREAD_EXECUTOR);
                return true;
            }
        }
        return false;
    }

    public final boolean LJIIL(long j, String str) {
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        Emoji emoji = new Emoji();
        emoji.setId(j);
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(str);
        emoji.setAnimateUrl(urlModel);
        return SelfEmojiDataRepository.f9692m.contains(emoji);
    }

    public final Emoji LJIIIZ(String str, String str2) {
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        String strLIZLLL = SelfEmojiDataOperationHelper.LIZLLL(str);
        Iterator it = ((ArrayList) SelfEmojiDataRepository.LIZLLL(true)).iterator();
        while (it.hasNext()) {
            Emoji emoji = (Emoji) it.next();
            if (emoji.sameByMd5(strLIZLLL) || emoji.sameByMd5(str2)) {
                return emoji;
            }
        }
        return null;
    }

    public final boolean LJIILJJIL(long j, String str) {
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        Emoji emoji = new Emoji();
        emoji.setId(j);
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(str);
        emoji.setAnimateUrl(urlModel);
        if (((Boolean) SelfEmojiIsCollectedOpt.LIZ.getValue()).booleanValue()) {
            CopyOnWriteArrayList<Emoji> copyOnWriteArrayList = SelfEmojiDataRepository.f9692m;
            if (copyOnWriteArrayList.isEmpty() && !SelfEmojiDataRepository.e) {
                List listLIZJ = C2177331A3c.LIZJ(Emoji.class, SelfEmojiDataRepository.LJ());
                if (((ArrayList) listLIZJ).isEmpty()) {
                    SelfEmojiDataRepository.e = true;
                } else {
                    copyOnWriteArrayList.clear();
                    copyOnWriteArrayList.addAll(listLIZJ);
                    SelfEmojiDataRepository.LIZIZ();
                }
            }
        }
        return SelfEmojiDataRepository.f9692m.contains(emoji);
    }

    public final boolean LIZLLL(List<C1741790vJm> batchAddEmojiItemList, String str, final InterfaceC1741830vJq listener) {
        Intrinsics.checkNotNullParameter(batchAddEmojiItemList, "batchAddEmojiItemList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMLog.i("batchAddEmoji start");
        Context contextLJFF = SelfEmojiDataOperationHelper.LJFF();
        C1741500vJJ c1741500vJJ = new C1741500vJJ();
        if (!NetworkUtils.isNetworkAvailable(contextLJFF)) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0vJZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1741830vJq interfaceC1741830vJq = listener;
                    String string = SelfEmojiDataOperationHelper.LJFF().getString(R.string.__res_0x7f112af5);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    interfaceC1741830vJq.onError(string);
                }
            });
            c1741500vJJ.LIZIZ("self_emoji_batch_create", "network not available ret", false);
            return false;
        }
        if (SelfEmojiDataRepository.a.LJII()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0vJa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1741830vJq interfaceC1741830vJq = listener;
                    String string = SelfEmojiDataOperationHelper.LJFF().getString(R.string.__res_0x7f112ae7);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    interfaceC1741830vJq.onError(string);
                }
            });
            c1741500vJJ.LIZIZ("self_emoji_batch_create", "emoji count limit", false);
            return false;
        }
        c1741500vJJ.LIZJ();
        Task.call(new ACallableS30S1200000_34(batchAddEmojiItemList, c1741500vJJ, str, 1), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS69S1200000_34(listener, str, c1741500vJJ, 0), Task.UI_THREAD_EXECUTOR);
        return true;
    }

    public final void LJIIJJI(String str, List hashList, Function1 callback) {
        Intrinsics.checkNotNullParameter(hashList, "hashList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EmojiApiUtil.LIZ.getEmojiExistedResource(CollectionsKt___CollectionsKt.joinToString$default(hashList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, (SelfEmojiServiceImpl$getExistedEmoji$1) new Function1<String, CharSequence>() { // from class: com.ss.android.ugc.aweme.emoji.service.SelfEmojiServiceImpl$getExistedEmoji$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(String str2) {
                String it = str2;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append('\"');
                sb.append(it);
                sb.append('\"');
                return StringBuilderCache.release(sb);
            }
        }, 24, null), str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS892S0100000_8(callback, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 139), 12), new AConsumerS121S0100000_34(new ALambdaS892S0100000_8(callback, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 140), 12));
    }

    public final boolean LJI(Emoji emoji, Map<String, String> logMap, boolean z) {
        UrlModel staticUrl;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
        if (SelfEmojiDataRepository.f9692m.contains(emoji)) {
            SelfEmojiDataOperationHelper.LJIIIIZZ(z, true, null, logMap, emoji);
        } else {
            if (emoji.getAnimateUrl() != null) {
                staticUrl = emoji.getAnimateUrl();
            } else {
                staticUrl = emoji.getStaticUrl();
            }
            if (staticUrl != null) {
                String str4 = "chat";
                if (z) {
                    str = "chat";
                } else {
                    str = UGCMonitor.EVENT_COMMENT;
                }
                if (ABIMEmojiMobOpt.LIZ() && (str3 = logMap.get("enter_from")) != null && str3.length() > 0) {
                    String str5 = logMap.get("enter_from");
                    if (str5 != null) {
                        str4 = str5;
                    }
                } else {
                    str4 = str;
                }
                String uri = staticUrl.getUri();
                List<String> urlList = staticUrl.getUrlList();
                String str6 = "";
                if (urlList == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                    str2 = "";
                }
                HashMap map = (HashMap) logMap;
                String stickerInfoSource = emoji.getStickerInfoSource();
                if (stickerInfoSource != null) {
                    str6 = stickerInfoSource;
                }
                map.put("sticker_info_source", str6);
                SelfEmojiDataOperationHelper.LIZ(new RunnableC1741520vJL(emoji.getStickerType(), emoji.getId(), emoji.getResourcesId(), uri, str2, str4, logMap, z));
                return true;
            }
        }
        return false;
    }

    public final boolean LJIIZILJ(boolean z, boolean z2, String str, Map<String, String> map, Emoji... emojis) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        return SelfEmojiDataOperationHelper.LJIIIIZZ(z, z2, str, map, (Emoji[]) Arrays.copyOf(emojis, emojis.length));
    }

    public final boolean LIZJ(final String str, final String str2, Map map, final String str3, String str4) {
        final String str5 = str4;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
        if (str5 == null) {
            str5 = "";
        }
        Context contextLJFF = SelfEmojiDataOperationHelper.LJFF();
        IMLog.i("addEmoji start");
        if (!NetworkUtils.isNetworkAvailable(contextLJFF)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLJFF, contextLJFF.getString(R.string.__res_0x7f112af5), null, null, 0, false, null, false, 252, null);
            return false;
        }
        if (SelfEmojiDataRepository.a.LJII()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLJFF, contextLJFF.getString(R.string.__res_0x7f112ae8), null, null, 0, false, null, false, 252, null);
            return false;
        }
        Task.call(new Callable() { // from class: X.0vJk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strLIZLLL;
                EmojiResponse emojiResponse;
                boolean z;
                C1741750vJi c1741750vJi = new C1741750vJi();
                int errorCode = 0;
                try {
                    String str6 = str5;
                    if (str6 != null && str6.length() > 0) {
                        strLIZLLL = str5;
                    } else {
                        strLIZLLL = SelfEmojiDataOperationHelper.LIZLLL(str);
                    }
                    EmojiCreate emojiCreateObtain = EmojiCreate.obtain(str2, str3, 0, 0, null);
                    if (emojiCreateObtain != null && (emojiResponse = EmojiApiUtil.LIZ.addSelfEmoji(strLIZLLL, emojiCreateObtain.getAnimateUrl(), emojiCreateObtain.getStaticUrl(), emojiCreateObtain.getAnimateType(), emojiCreateObtain.getStaticType(), emojiCreateObtain.getWidth(), emojiCreateObtain.getHeight(), "personal_upload").get()) != null) {
                        c1741750vJi.LIZJ = emojiResponse.status_msg;
                        List<Emoji> listLJJLIIIJLJLI = emojiResponse.LJJLIIIJLJLI();
                        if (emojiResponse.status_code == 7280 && listLJJLIIIJLJLI != null && (!listLJJLIIIJLJLI.isEmpty())) {
                            emojiResponse.status_code = 0;
                            emojiResponse.status_msg = "";
                        }
                        int i = emojiResponse.status_code;
                        c1741750vJi.LIZLLL = i;
                        if (i == 0 && !CollectionUtils.isEmpty(listLJJLIIIJLJLI)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1741750vJi.LIZ = z;
                        if (z) {
                            Intrinsics.checkNotNull(listLJJLIIIJLJLI);
                            Emoji emoji = (Emoji) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLIIIJLJLI);
                            if (emoji != null) {
                                String str7 = str2;
                                c1741750vJi.LJFF = emoji;
                                SelfEmojiDataOperationHelper.LIZJ(emoji, str7);
                                SelfEmojiDataRepository.a.LIZ(1, c1741750vJi.LIZJ, CollectionsKt__CollectionsJVMKt.listOf(emoji), c1741750vJi.LIZ);
                                return c1741750vJi;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.self.SelfEmojiDataOperationHelper$addEmoji$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    if (e.getCause() instanceof ApiServerException) {
                        ApiException apiException = (ApiException) e.getCause();
                        if (apiException != null) {
                            errorCode = apiException.getErrorCode();
                        }
                        c1741750vJi.LJ = errorCode;
                    }
                }
                return c1741750vJi;
            }
        }, Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS61S0110000_34(mutableMap, 1), Task.UI_THREAD_EXECUTOR);
        return true;
    }

    public final void LJ(int i, long j, long j2, String str, String str2, String str3, Map map, boolean z) {
        SelfEmojiDataOperationHelper.LIZ(new RunnableC1741520vJL(i, j, j2, str, str2, str3, map, z));
    }
}
