package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nKK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434610nKK implements InterfaceC1433620nIj {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final List<Sticker> LIZIZ;

    public final List<Sticker> LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1433620nIj
    public final void LIZIZ() {
        C1435430nLe.LIZIZ(this.LIZ).LIZIZ().G4(C1431860nFt.LJIIIZ, new InterfaceC1436400nND() { // from class: X.0nKJ
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                ALogger.e("LiveAreaSmallBeautyHelper", "Area small item beauty load failed.");
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(final EffectChannelResponse effectChannelResponse) {
                if (effectChannelResponse != null && !Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final C1434610nKK c1434610nKK = this.LIZ;
                    normalExecutor.submit(new Runnable() { // from class: X.0nKI
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                r12 = this;
                                X.0nKK r6 = r1
                                com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse r0 = r2
                                java.util.List r1 = r0.getAllCategoryEffects()
                                java.lang.String r5 = "ab_group"
                                java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> r0 = r6.LIZIZ
                                java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                                r0.clear()
                                java.util.Iterator r11 = r1.iterator()
                            L15:
                                boolean r0 = r11.hasNext()
                                if (r0 == 0) goto Lbe
                                java.lang.Object r7 = r11.next()
                                com.ss.android.ugc.effectmanager.effect.model.Effect r7 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r7
                                int r0 = r7.getEffectType()
                                r3 = 1
                                r10 = 0
                                if (r0 != r3) goto L35
                                java.util.List r0 = r7.getChildEffects()
                                boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
                                if (r0 != 0) goto L35
                                r9 = 1
                                goto L36
                            L35:
                                r9 = 0
                            L36:
                                com.google.gson.JsonParser r1 = new com.google.gson.JsonParser     // Catch: java.lang.Throwable -> L69
                                r1.<init>()     // Catch: java.lang.Throwable -> L69
                                java.lang.String r0 = r7.getExtra()     // Catch: java.lang.Throwable -> L69
                                com.google.gson.JsonElement r0 = r1.parse(r0)     // Catch: java.lang.Throwable -> L69
                                com.google.gson.JsonObject r1 = r0.getAsJsonObject()     // Catch: java.lang.Throwable -> L69
                                boolean r8 = r1.has(r5)     // Catch: java.lang.Throwable -> L69
                                if (r8 == 0) goto L66
                                com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r0 = com.bytedance.android.live.effect.base.setting.LiveEffectSettings.LIVE_SMALL_BEAUTY_AB_GROUP     // Catch: java.lang.Throwable -> L6c
                                java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Throwable -> L6c
                                java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L6c
                                com.google.gson.JsonElement r0 = r1.get(r5)     // Catch: java.lang.Throwable -> L6c
                                int r1 = r0.getAsInt()     // Catch: java.lang.Throwable -> L6c
                                if (r2 == 0) goto L66
                                int r0 = r2.intValue()     // Catch: java.lang.Throwable -> L6c
                                if (r0 != r1) goto L66
                                goto L67
                            L66:
                                r3 = 0
                            L67:
                                r10 = r3
                                goto L7d
                            L69:
                                r4 = move-exception
                                r8 = 0
                                goto L6d
                            L6c:
                                r4 = move-exception
                            L6d:
                                java.lang.String r3 = "c.b.a.l.ef.liv335"
                                java.lang.String r2 = "syaresma1itbeasu"
                                java.lang.String r1 = "java/lang/Throwable"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                java.lang.String r0 = "LiveAreaSmallBeautyHelper"
                                com.bytedance.android.live.core.log.ALogger.e(r0, r4)
                            L7d:
                                java.util.ArrayList r4 = new java.util.ArrayList
                                r4.<init>()
                                if (r9 == 0) goto Lb4
                                if (r8 == 0) goto L88
                                if (r10 == 0) goto Lb4
                            L88:
                                java.lang.String r3 = r7.getResourceId()
                                java.util.List r0 = r7.getChildEffects()
                                if (r0 == 0) goto Lb4
                                java.util.Iterator r2 = r0.iterator()
                            L96:
                                boolean r0 = r2.hasNext()
                                if (r0 == 0) goto Lb4
                                java.lang.Object r0 = r2.next()
                                com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
                                com.bytedance.android.livesdkapi.depend.model.Sticker r1 = r6.LJ(r0, r3)
                                java.util.List r0 = r1.getComposerConfigList()
                                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                                if (r0 == 0) goto L96
                                r4.add(r1)
                                goto L96
                            Lb4:
                                r0 = 0
                                com.bytedance.android.livesdkapi.depend.model.Sticker r0 = r6.LJ(r7, r0)
                                r0.setSubStickers(r4)
                                goto L15
                            Lbe:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1434590nKI.run():void");
                        }
                    });
                }
            }
        }, true, true);
    }

    @Override // X.InterfaceC1433620nIj
    public final String LIZ() {
        Sticker next;
        String replaceBeauty;
        Iterator<Sticker> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getName(), "美白")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Sticker sticker = next;
        if (sticker != null && (replaceBeauty = sticker.getReplaceBeauty()) != null) {
            return replaceBeauty;
        }
        return "";
    }

    public C1434610nKK(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = new CopyOnWriteArrayList();
    }

    public final List<C1435700nM5> LIZJ(List<C1435700nM5> oldList) {
        C1435700nM5 next;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        ALogger.d("COMMODITY_NO_FILTER", "start to replace beauty resources");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(oldList);
        Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            final Sticker sticker = (Sticker) it.next();
            Iterator<C1435700nM5> it2 = oldList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    C1435700nM5 c1435700nM5 = next;
                    if (Intrinsics.areEqual(c1435700nM5.LIZ, C1431860nFt.LJIIIIZZ) && Intrinsics.areEqual(c1435700nM5.LIZIZ, sticker.getReplaceBeauty())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            final C1435700nM5 c1435700nM52 = next;
            if (c1435700nM52 != null) {
                arrayList.remove(c1435700nM52);
                final C1435700nM5 c1435700nM53 = new C1435700nM5(c1435700nM52.LIZ, sticker.getEffectId(), c1435700nM52.LJI, sticker.getResourceId(), sticker.getUnzipPath(), c1435700nM52.LJ, c1435700nM52.LJFF);
                c1435700nM53.LJIIIZ = c1435700nM52.LJIIIZ;
                ((ArrayList) c1435700nM53.LJII).addAll(c1435700nM52.LJII);
                List<C1435850nMK> list = c1435700nM53.LJIIIIZZ;
                List<C1435850nMK> list2 = c1435700nM52.LJIIIIZZ;
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = ((ArrayList) list2).iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    C1435850nMK c1435850nMK = (C1435850nMK) next2;
                    Iterator<T> it4 = sticker.getComposerConfigList().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            Object next3 = it4.next();
                            if (Intrinsics.areEqual(((C1434790nKc) next3).LJFF(), c1435850nMK.LIZ)) {
                                if (next3 != null) {
                                    arrayList2.add(next2);
                                }
                            }
                        }
                    }
                }
                ((ArrayList) list).addAll(arrayList2);
                c1435700nM53.LJIILIIL = c1435700nM52.LJIILIIL;
                ALogger.d("COMMODITY_NO_FILTER", new InterfaceC212618182j() { // from class: X.0nKL
                    @Override // X.InterfaceC212618182j
                    public final String generate() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("beauty replaced: name: ");
                        sb.append(sticker.getName());
                        sb.append(", global_effectId: ");
                        sb.append(c1435700nM52.LIZIZ);
                        sb.append(", area_effectId: ");
                        sb.append(sticker.getEffectId());
                        sb.append(", tagList: ");
                        sb.append(c1435700nM53.LJIIIIZZ);
                        return StringBuilderCache.release(sb);
                    }
                });
                arrayList.add(c1435700nM53);
            }
        }
        return arrayList;
    }

    public final Sticker LJ(Effect effect, String str) {
        String extra;
        String asString;
        String asString2;
        String asString3;
        final Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
        stickerLIZIZ.setParentResId(str);
        try {
            extra = effect.getExtra();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.liv335", "haresma1itef", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveAreaSmallBeautyHelper", th);
        }
        if (extra != null && extra.length() != 0) {
            JsonObject asJsonObject = new JsonParser().parse(effect.getExtra()).getAsJsonObject();
            if (asJsonObject.has("ab_group")) {
                Integer value = LiveEffectSettings.LIVE_SMALL_BEAUTY_AB_GROUP.getValue();
                int asInt = asJsonObject.get("ab_group").getAsInt();
                if (value == null || value.intValue() != asInt) {
                    Intrinsics.checkNotNull(stickerLIZIZ);
                    return stickerLIZIZ;
                }
            }
            JsonElement jsonElement = asJsonObject.get("video_tag");
            String str2 = "";
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            JsonElement jsonElement2 = asJsonObject.get("replace_livebeauty");
            if (jsonElement2 != null) {
                asString2 = jsonElement2.getAsString();
            } else {
                asString2 = null;
            }
            stickerLIZIZ.setReplaceBeauty(asString2);
            JsonElement jsonElement3 = asJsonObject.get("beautyConfig");
            if (jsonElement3 != null && (asString3 = jsonElement3.getAsString()) != null) {
                str2 = asString3;
            }
            List<C1434790nKc> list = (List) GsonHelper.get().fromJson(new JsonParser().parse(str2).getAsJsonObject().getAsJsonArray("items"), new TypeToken<List<? extends C1434790nKc>>() { // from class: X.0nKM
            }.getType());
            Intrinsics.checkNotNull(list);
            stickerLIZIZ.setComposerConfigList(list);
            stickerLIZIZ.setVideoTag(asString);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                stickerLIZIZ.getUpdateKeys().add(((C1434790nKc) it.next()).LJFF());
            }
            List<Sticker> list2 = this.LIZIZ;
            Intrinsics.checkNotNull(stickerLIZIZ);
            ((CopyOnWriteArrayList) list2).add(stickerLIZIZ);
            ALogger.d("COMMODITY_NO_FILTER", new InterfaceC212618182j() { // from class: X.0PHD
                @Override // X.InterfaceC212618182j
                public final String generate() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloaded area small item beauty: ");
                    sb.append(stickerLIZIZ);
                    return StringBuilderCache.release(sb);
                }
            });
            if (!C1435430nLe.LIZIZ(this.LIZ).LIZIZ().H4(stickerLIZIZ)) {
                C1435430nLe.LIZIZ(this.LIZ).LIZIZ().E4(new InterfaceC1435540nLp() { // from class: X.0nKN
                    @Override // X.InterfaceC1435540nLp
                    public final void LJJLIIIJILLIZJL(String str3, Sticker sticker, ExceptionResult exceptionResult) {
                    }

                    @Override // X.InterfaceC1435540nLp
                    public final void LJZI(Sticker sticker, String str3) {
                    }

                    @Override // X.InterfaceC1435540nLp
                    public final void LLJJI(Sticker sticker) {
                    }
                }, stickerLIZIZ, C1431860nFt.LJIIIZ);
            }
            Intrinsics.checkNotNull(stickerLIZIZ);
            return stickerLIZIZ;
        }
        Intrinsics.checkNotNull(stickerLIZIZ);
        return stickerLIZIZ;
    }
}
