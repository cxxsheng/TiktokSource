package com.bytedance.android.live.effect.composer;

import X.C1431860nFt;
import X.InterfaceC212618182j;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS131S0101000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes25.dex */
public final class LiveComposerRepelHelper {
    public static final Map<String, List<String>> LJIIIIZZ = MapsKt__MapsKt.mapOf(TuplesKt.to(C1431860nFt.LIZJ, CollectionsKt__CollectionsJVMKt.listOf("effect_gift")), TuplesKt.to("live_camera_move", CollectionsKt__CollectionsJVMKt.listOf("effect_gift")));
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public Disposable LIZIZ;
    public final Map<String, Integer> LIZJ;
    public final Map<String, Map<Long, String>> LIZLLL;
    public final Map<String, Integer> LJ;
    public final Map<String, List<Long>> LJFF;
    public int LJI;
    public int LJII;

    public final void LJ(boolean z) {
        if (!z) {
            ((HashMap) this.LIZJ).clear();
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.LIZIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LIZIZ = null;
        }
    }

    public LiveComposerRepelHelper(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZJ = new HashMap();
        this.LIZLLL = new HashMap();
        this.LJ = new HashMap();
        this.LJFF = new HashMap();
    }

    public final int LIZ(String panel) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(panel, "panel");
        List<String> list = LJIIIIZZ.get(panel);
        int i = 0;
        if (list != null) {
            Iterator<String> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                Integer num = (Integer) ((HashMap) this.LJ).get(it.next());
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                i += iIntValue;
            }
        }
        return i;
    }

    public final int LIZIZ(String panel) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Integer num = (Integer) ((HashMap) this.LIZJ).get(panel);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(panel);
        sb.append(" find repel stats ");
        sb.append(iIntValue);
        ALogger.d("LiveComposerRepelHelper", StringBuilderCache.release(sb));
        return iIntValue;
    }

    public final boolean LIZJ(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Map mapEmptyMap = (Map) ((HashMap) this.LIZLLL).get(panel);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        for (Map.Entry entry : mapEmptyMap.entrySet()) {
            String str = (String) entry.getValue();
            long jLongValue = ((Number) entry.getKey()).longValue();
            List list = (List) ((HashMap) this.LJFF).get(str);
            if (list == null || !list.contains(Long.valueOf(jLongValue)) || LIZ(str) <= 0) {
                return false;
            }
        }
        return true;
    }

    public final void LIZLLL(int i) {
        this.LJI = i;
        if (this.LJII > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post change beauty interceptor stats:");
            sb.append(this.LJII);
            ALogger.d("LiveComposerRepelHelper", StringBuilderCache.release(sb));
            return;
        }
        if (i == 0) {
            ((HashMap) this.LIZJ).put(C1431860nFt.LJIIIIZZ, Integer.valueOf(i));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SMALL_ITEM_BEAUTY stats: ");
            sb2.append(this.LJI);
            ALogger.e("LiveComposerRepelHelper", StringBuilderCache.release(sb2));
            return;
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.LIZIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LIZIZ = null;
        }
        this.LIZIZ = Observable.timer(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(this, i, 17), 358), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(183), 358));
    }

    public final void LJFF(final boolean z, final String panel, Sticker sticker) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Long lValueOf;
        Long lValueOf2;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        long id;
        long id2;
        List list;
        int iIntValue10;
        Intrinsics.checkNotNullParameter(panel, "panel");
        long id3 = 0;
        Long lValueOf3 = null;
        int iIntValue11 = 0;
        if (Intrinsics.areEqual(panel, "livegame")) {
            if (z) {
                Map<String, Integer> map = this.LIZJ;
                String str = C1431860nFt.LJIIJ;
                Integer num = (Integer) ((HashMap) map).get(str);
                if (num != null) {
                    iIntValue10 = num.intValue();
                } else {
                    iIntValue10 = 0;
                }
                if (sticker != null && (sticker.getStickerFeature() & 2) > 0) {
                    ((HashMap) this.LIZJ).put(str, Integer.valueOf(iIntValue10 + 1));
                    Map linkedHashMap = (Map) ((HashMap) this.LIZLLL).get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    Map<String, Map<Long, String>> map2 = this.LIZLLL;
                    if (sticker != null) {
                        id3 = sticker.getId();
                    }
                    linkedHashMap.put(Long.valueOf(id3), panel);
                    ((HashMap) map2).put(str, linkedHashMap);
                }
            } else {
                Map<String, Integer> map3 = this.LIZJ;
                String str2 = C1431860nFt.LJIIJ;
                Integer num2 = (Integer) ((HashMap) map3).get(str2);
                if (num2 != null) {
                    int iIntValue12 = num2.intValue();
                    if (sticker != null && (sticker.getStickerFeature() & 2) > 0) {
                        ((HashMap) this.LIZJ).put(str2, Integer.valueOf(iIntValue12 - 1));
                        Object obj = ((HashMap) this.LIZLLL).get(str2);
                        if (obj != null) {
                            if (sticker != null) {
                                lValueOf3 = Long.valueOf(sticker.getId());
                            }
                            TypeIntrinsics.asMutableMap(obj).remove(lValueOf3);
                        }
                    }
                }
            }
        } else {
            String str3 = C1431860nFt.LIZJ;
            if (Intrinsics.areEqual(panel, str3)) {
                if (z) {
                    Map<String, Integer> map4 = this.LIZJ;
                    String str4 = C1431860nFt.LJIIIIZZ;
                    Integer num3 = (Integer) ((HashMap) map4).get(str4);
                    if (num3 != null) {
                        iIntValue4 = num3.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    if (sticker != null && (sticker.getStickerFeature() & 4) > 0) {
                        LIZLLL(iIntValue4 + 1);
                        Map linkedHashMap2 = (Map) ((HashMap) this.LIZLLL).get(str4);
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        Map<String, Map<Long, String>> map5 = this.LIZLLL;
                        if (sticker != null) {
                            id2 = sticker.getId();
                        } else {
                            id2 = 0;
                        }
                        linkedHashMap2.put(Long.valueOf(id2), panel);
                        ((HashMap) map5).put(str4, linkedHashMap2);
                    }
                    Map<String, Integer> map6 = this.LIZJ;
                    String str5 = C1431860nFt.LIZIZ;
                    Integer num4 = (Integer) ((HashMap) map6).get(str5);
                    if (num4 != null) {
                        iIntValue5 = num4.intValue();
                    } else {
                        iIntValue5 = 0;
                    }
                    if (sticker != null && (sticker.getStickerFeature() & 8) > 0) {
                        ((HashMap) this.LIZJ).put(str5, Integer.valueOf(iIntValue5 + 1));
                        Map linkedHashMap3 = (Map) ((HashMap) this.LIZLLL).get(str5);
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap();
                        }
                        Map<String, Map<Long, String>> map7 = this.LIZLLL;
                        if (sticker != null) {
                            id = sticker.getId();
                        } else {
                            id = 0;
                        }
                        linkedHashMap3.put(Long.valueOf(id), panel);
                        ((HashMap) map7).put(str5, linkedHashMap3);
                    }
                    Map<String, Integer> map8 = this.LIZJ;
                    String str6 = C1431860nFt.LIZ;
                    Integer num5 = (Integer) ((HashMap) map8).get(str6);
                    if (num5 != null) {
                        iIntValue6 = num5.intValue();
                    } else {
                        iIntValue6 = 0;
                    }
                    if (sticker != null) {
                        if ((sticker.getStickerFeature() & 1) > 0) {
                            ((HashMap) this.LIZJ).put(str6, Integer.valueOf(iIntValue6 + 1));
                            Map linkedHashMap4 = (Map) ((HashMap) this.LIZLLL).get(str6);
                            if (linkedHashMap4 == null) {
                                linkedHashMap4 = new LinkedHashMap();
                            }
                            Map<String, Map<Long, String>> map9 = this.LIZLLL;
                            if (sticker != null) {
                                id3 = sticker.getId();
                            }
                            linkedHashMap4.put(Long.valueOf(id3), panel);
                            ((HashMap) map9).put(str6, linkedHashMap4);
                        }
                        if (sticker != null) {
                            if ((sticker.getStickerFeature() & 16) > 0) {
                                Integer num6 = (Integer) ((HashMap) this.LIZJ).get("livebody");
                                if (num6 != null) {
                                    iIntValue9 = num6.intValue();
                                } else {
                                    iIntValue9 = 0;
                                }
                                ((HashMap) this.LIZJ).put("livebody", Integer.valueOf(iIntValue9 + 1));
                                Map linkedHashMap5 = (Map) ((HashMap) this.LIZLLL).get("livebody");
                                if (linkedHashMap5 == null) {
                                    linkedHashMap5 = new LinkedHashMap();
                                }
                                Map<String, Map<Long, String>> map10 = this.LIZLLL;
                                linkedHashMap5.put(Long.valueOf(sticker.getId()), panel);
                                ((HashMap) map10).put("livebody", linkedHashMap5);
                            }
                            if ((sticker.getStickerFeature() & 2) > 0) {
                                Map<String, Integer> map11 = this.LIZJ;
                                String str7 = C1431860nFt.LJIIJ;
                                Integer num7 = (Integer) ((HashMap) map11).get(str7);
                                if (num7 != null) {
                                    iIntValue8 = num7.intValue();
                                } else {
                                    iIntValue8 = 0;
                                }
                                ((HashMap) this.LIZJ).put(str7, Integer.valueOf(iIntValue8 + 1));
                                Map linkedHashMap6 = (Map) ((HashMap) this.LIZLLL).get(str7);
                                if (linkedHashMap6 == null) {
                                    linkedHashMap6 = new LinkedHashMap();
                                }
                                Map<String, Map<Long, String>> map12 = this.LIZLLL;
                                linkedHashMap6.put(Long.valueOf(sticker.getId()), panel);
                                ((HashMap) map12).put(str7, linkedHashMap6);
                            }
                        }
                    }
                    if (LiveEffectSettings.LIVE_EFFECT_ENABLE_INDEPENDENT_CAMERA_MOVEMENT_PANEL.getValue().booleanValue() && sticker != null && (sticker.getStickerFeature() & 128) > 0) {
                        Integer num8 = (Integer) ((HashMap) this.LIZJ).get("live_camera_move");
                        if (num8 != null) {
                            iIntValue7 = num8.intValue();
                        } else {
                            iIntValue7 = 0;
                        }
                        ((HashMap) this.LIZJ).put("live_camera_move", Integer.valueOf(iIntValue7 + 1));
                        Map linkedHashMap7 = (Map) ((HashMap) this.LIZLLL).get("live_camera_move");
                        if (linkedHashMap7 == null) {
                            linkedHashMap7 = new LinkedHashMap();
                        }
                        Map<String, Map<Long, String>> map13 = this.LIZLLL;
                        linkedHashMap7.put(Long.valueOf(sticker.getId()), panel);
                        ((HashMap) map13).put("live_camera_move", linkedHashMap7);
                    }
                } else {
                    Map<String, Integer> map14 = this.LIZJ;
                    String str8 = C1431860nFt.LJIIIIZZ;
                    Integer num9 = (Integer) ((HashMap) map14).get(str8);
                    if (num9 != null) {
                        int iIntValue13 = num9.intValue();
                        Disposable disposable = this.LIZIZ;
                        if (disposable != null && !disposable.isDisposed()) {
                            iIntValue13 = this.LJI;
                            Disposable disposable2 = this.LIZIZ;
                            if (disposable2 != null) {
                                disposable2.dispose();
                            }
                            this.LIZIZ = null;
                        }
                        int i = iIntValue13 - 1;
                        if (sticker != null && (sticker.getStickerFeature() & 4) > 0) {
                            LIZLLL(i);
                            Object obj2 = ((HashMap) this.LIZLLL).get(str8);
                            if (obj2 != null) {
                                if (sticker != null) {
                                    lValueOf2 = Long.valueOf(sticker.getId());
                                } else {
                                    lValueOf2 = null;
                                }
                                TypeIntrinsics.asMutableMap(obj2).remove(lValueOf2);
                            }
                        }
                    }
                    Map<String, Integer> map15 = this.LIZJ;
                    String str9 = C1431860nFt.LIZIZ;
                    Integer num10 = (Integer) ((HashMap) map15).get(str9);
                    if (num10 != null) {
                        int iIntValue14 = num10.intValue();
                        if (sticker != null && (sticker.getStickerFeature() & 8) > 0) {
                            ((HashMap) this.LIZJ).put(str9, Integer.valueOf(iIntValue14 - 1));
                            Object obj3 = ((HashMap) this.LIZLLL).get(str9);
                            if (obj3 != null) {
                                if (sticker != null) {
                                    lValueOf = Long.valueOf(sticker.getId());
                                } else {
                                    lValueOf = null;
                                }
                                TypeIntrinsics.asMutableMap(obj3).remove(lValueOf);
                            }
                        }
                    }
                    Map<String, Integer> map16 = this.LIZJ;
                    String str10 = C1431860nFt.LIZ;
                    Integer num11 = (Integer) ((HashMap) map16).get(str10);
                    if (num11 != null) {
                        int iIntValue15 = num11.intValue();
                        if (sticker != null && (sticker.getStickerFeature() & 1) > 0) {
                            ((HashMap) this.LIZJ).put(str10, Integer.valueOf(iIntValue15 - 1));
                            Object obj4 = ((HashMap) this.LIZLLL).get(str10);
                            if (obj4 != null) {
                                if (sticker != null) {
                                    lValueOf3 = Long.valueOf(sticker.getId());
                                }
                                TypeIntrinsics.asMutableMap(obj4).remove(lValueOf3);
                            }
                        }
                    }
                    if (sticker != null) {
                        if ((sticker.getStickerFeature() & 16) > 0) {
                            Integer num12 = (Integer) ((HashMap) this.LIZJ).get("livebody");
                            if (num12 != null) {
                                ((HashMap) this.LIZJ).put("livebody", Integer.valueOf(num12.intValue() - 1));
                            }
                            Map map17 = (Map) ((HashMap) this.LIZLLL).get("livebody");
                            if (map17 != null) {
                                map17.remove(Long.valueOf(sticker.getId()));
                            }
                        }
                        if ((sticker.getStickerFeature() & 2) > 0) {
                            Map<String, Integer> map18 = this.LIZJ;
                            String str11 = C1431860nFt.LJIIJ;
                            Integer num13 = (Integer) ((HashMap) map18).get(str11);
                            if (num13 != null) {
                                ((HashMap) this.LIZJ).put(str11, Integer.valueOf(num13.intValue() - 1));
                            }
                            Map map19 = (Map) ((HashMap) this.LIZLLL).get(str11);
                            if (map19 != null) {
                                map19.remove(Long.valueOf(sticker.getId()));
                            }
                        }
                    }
                    if (LiveEffectSettings.LIVE_EFFECT_ENABLE_INDEPENDENT_CAMERA_MOVEMENT_PANEL.getValue().booleanValue() && sticker != null && (sticker.getStickerFeature() & 128) > 0) {
                        Integer num14 = (Integer) ((HashMap) this.LIZJ).get("live_camera_move");
                        if (num14 != null) {
                            ((HashMap) this.LIZJ).put("live_camera_move", Integer.valueOf(num14.intValue() - 1));
                        }
                        Map map20 = (Map) ((HashMap) this.LIZLLL).get("live_camera_move");
                        if (map20 != null) {
                            map20.remove(Long.valueOf(sticker.getId()));
                        }
                    }
                }
            } else if (Intrinsics.areEqual(panel, "effect_gift")) {
                if (z) {
                    Disposable disposable3 = this.LIZIZ;
                    if (disposable3 != null && !disposable3.isDisposed()) {
                        Disposable disposable4 = this.LIZIZ;
                        if (disposable4 != null) {
                            disposable4.dispose();
                        }
                        this.LIZIZ = null;
                    }
                    LIZLLL(0);
                    this.LJII++;
                } else {
                    this.LJII--;
                    LIZLLL(this.LJI);
                }
            } else if (Intrinsics.areEqual(panel, "livedigitavatar")) {
                if (z) {
                    Integer num15 = (Integer) ((HashMap) this.LIZJ).get("livebody");
                    if (num15 != null) {
                        iIntValue2 = num15.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    ((HashMap) this.LIZJ).put("livebody", Integer.valueOf(iIntValue2 + 1));
                    Integer num16 = (Integer) ((HashMap) this.LIZJ).get("theme_event");
                    if (num16 != null) {
                        iIntValue3 = num16.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    ((HashMap) this.LIZJ).put("theme_event", Integer.valueOf(iIntValue3 + 1));
                    if (sticker != null) {
                        Map linkedHashMap8 = (Map) ((HashMap) this.LIZLLL).get("theme_event");
                        if (linkedHashMap8 == null) {
                            linkedHashMap8 = new LinkedHashMap();
                        }
                        Map<String, Map<Long, String>> map21 = this.LIZLLL;
                        linkedHashMap8.put(Long.valueOf(sticker.getId()), panel);
                        ((HashMap) map21).put("theme_event", linkedHashMap8);
                        Map linkedHashMap9 = (Map) ((HashMap) this.LIZLLL).get("livebody");
                        if (linkedHashMap9 == null) {
                            linkedHashMap9 = new LinkedHashMap();
                        }
                        Map<String, Map<Long, String>> map22 = this.LIZLLL;
                        linkedHashMap9.put(Long.valueOf(sticker.getId()), panel);
                        ((HashMap) map22).put("livebody", linkedHashMap9);
                    }
                } else {
                    Integer num17 = (Integer) ((HashMap) this.LIZJ).get("livebody");
                    if (num17 != null) {
                        ((HashMap) this.LIZJ).put("livebody", Integer.valueOf(num17.intValue() - 1));
                    }
                    Integer num18 = (Integer) ((HashMap) this.LIZJ).get("theme_event");
                    if (num18 != null) {
                        ((HashMap) this.LIZJ).put("theme_event", Integer.valueOf(num18.intValue() - 1));
                    }
                    if (sticker != null) {
                        Map map23 = (Map) ((HashMap) this.LIZLLL).get("theme_event");
                        if (map23 != null) {
                            map23.remove(Long.valueOf(sticker.getId()));
                        }
                        Map map24 = (Map) ((HashMap) this.LIZLLL).get("livebody");
                        if (map24 != null) {
                            map24.remove(Long.valueOf(sticker.getId()));
                        }
                    }
                }
            } else if (Intrinsics.areEqual(panel, "zongyiyouxi")) {
                if (z) {
                    Integer num19 = (Integer) ((HashMap) this.LIZJ).get(str3);
                    if (num19 != null) {
                        iIntValue = num19.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    ((HashMap) this.LIZJ).put(str3, Integer.valueOf(iIntValue + 1));
                    Map linkedHashMap10 = (Map) ((HashMap) this.LIZLLL).get(str3);
                    if (linkedHashMap10 == null) {
                        linkedHashMap10 = new LinkedHashMap();
                    }
                    Map<String, Map<Long, String>> map25 = this.LIZLLL;
                    if (sticker != null) {
                        id3 = sticker.getId();
                    }
                    linkedHashMap10.put(Long.valueOf(id3), panel);
                    ((HashMap) map25).put(str3, linkedHashMap10);
                } else {
                    Integer num20 = (Integer) ((HashMap) this.LIZJ).get(str3);
                    if (num20 != null) {
                        ((HashMap) this.LIZJ).put(str3, Integer.valueOf(num20.intValue() - 1));
                    }
                    Object obj5 = ((HashMap) this.LIZLLL).get(str3);
                    if (obj5 != null) {
                        if (sticker != null) {
                            lValueOf3 = Long.valueOf(sticker.getId());
                        }
                        TypeIntrinsics.asMutableMap(obj5).remove(lValueOf3);
                    }
                }
            }
        }
        ALogger.d("LiveComposerRepelHelper", new InterfaceC212618182j() { // from class: X.0nMH
            @Override // X.InterfaceC212618182j
            public final String generate() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(z);
                sb.append(' ');
                sb.append(panel);
                sb.append(" repel if need ");
                sb.append(this.LIZJ);
                return StringBuilderCache.release(sb);
            }
        });
        if (sticker != null && sticker.isHighCost()) {
            if (z) {
                Integer num21 = (Integer) ((HashMap) this.LJ).get(panel);
                if (num21 != null) {
                    iIntValue11 = num21.intValue();
                }
                ((HashMap) this.LJ).put(panel, Integer.valueOf(iIntValue11 + 1));
                if (sticker != null) {
                    List arrayList = (List) ((HashMap) this.LJFF).get(panel);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    Map<String, List<Long>> map26 = this.LJFF;
                    arrayList.add(Long.valueOf(sticker.getId()));
                    ((HashMap) map26).put(panel, arrayList);
                    return;
                }
                return;
            }
            if (((Integer) ((HashMap) this.LJ).get(panel)) != null) {
                ((HashMap) this.LJ).put(panel, Integer.valueOf(r0.intValue() - 1));
            }
            if (sticker == null || (list = (List) ((HashMap) this.LJFF).get(panel)) == null) {
                return;
            }
            list.remove(Long.valueOf(sticker.getId()));
        }
    }
}
