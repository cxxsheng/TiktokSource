package X;

import X.C13PG;
import X.C13PH;
import X.C13QI;
import X.C13QJ;
import X.C13QU;
import X.C13RI;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SelectBitrateInput;
import com.ss.android.ugc.playerkit.simapicommon.model.SelectBitrateRecord;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.13PG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13PG {
    public static final C13PH LIZ = PlayerSettingCenter.getBandwidthFactorConfig();
    public static final C471160ISx LIZIZ = PlayerSettingCenter.getBitrateSelectRecordConfig();
    public static final ICacheManager.CacheMode LIZJ;

    static {
        ICacheManager.CacheMode cacheMode;
        C13PK c13pk = ICacheManager.CacheMode.Companion;
        Integer bandwidthFactorCacheConfig = PlayerSettingCenter.getBandwidthFactorCacheConfig();
        Intrinsics.checkNotNullExpressionValue(bandwidthFactorCacheConfig, "<get-bandwidthFactorCacheConfig>(...)");
        int iIntValue = bandwidthFactorCacheConfig.intValue();
        c13pk.getClass();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                cacheMode = ICacheManager.CacheMode.FromMemory;
            } else {
                cacheMode = ICacheManager.CacheMode.FirstMemoryThenDisk;
            }
        } else {
            cacheMode = ICacheManager.CacheMode.FromDisk;
        }
        LIZJ = cacheMode;
    }

    public static boolean LIZIZ(int i) {
        C13TB c13tb = C1232350i46.LIZ;
        if (TextUtils.equals(c13tb.LIZJ, c13tb.LIZIZ) && i <= LIZ.LJI()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v67, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, com.ss.android.ugc.playerkit.simapicommon.model.SelectBitrateRecord] */
    @JvmStatic
    public static final int LIZ(SimVideoUrlModel simVideoUrlModel, int i, C13OL c13ol) {
        String sourceId;
        String sourceId2;
        C13TB c13tb;
        final SimVideoUrlModel simVideoUrlModelLIZIZ;
        final int iMax;
        Object objExecCommand;
        final int iIntValue;
        Object objExecCommand2;
        final int iIntValue2;
        final InterfaceC20045313Om selectFunc = c13ol;
        Intrinsics.checkNotNullParameter(selectFunc, "selectFunc");
        if (!PlayerSettingCenter.isEnableBandwidthFactor().booleanValue()) {
            return i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("=======getBandwidthFactor: ");
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        sb.append("=======");
        StringBuilderCache.release(sb);
        float fMax = 1.0f;
        if (PlayerSettingCenter.isEnableBandwidthFactor().booleanValue() && (simVideoUrlModelLIZIZ = (c13tb = C1232350i46.LIZ).LIZIZ()) != null && simVideoUrlModel != null) {
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(c13tb.LJ(simVideoUrlModel.getSourceId()));
            if (listFilterNotNull == null) {
                listFilterNotNull = new ArrayList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(((SimVideoUrlModel) it.next()).getSourceId());
            }
            int iIndexOf = arrayList.indexOf(simVideoUrlModel.getSourceId());
            if (iIndexOf != -1) {
                if (LIZIZ(iIndexOf)) {
                    C13PH c13ph = LIZ;
                    iMax = Math.max(c13ph.LJIILLIIL() * 8192, Math.min(i, c13ph.LJIIJ() * 8192));
                } else {
                    C13PH c13ph2 = LIZ;
                    iMax = Math.max(c13ph2.LJIIZILJ() * 8192, Math.min(i, c13ph2.LJIIJJI() * 8192));
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                Iterator it2 = listFilterNotNull.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((SimVideoUrlModel) it2.next()).getSourceId());
                }
                int iIndexOf2 = arrayList2.indexOf(simVideoUrlModelLIZIZ.getSourceId());
                if (iIndexOf2 != -1) {
                    C13PH c13ph3 = LIZ;
                    int iMax2 = Math.max(0, c13ph3.LIZIZ() + iIndexOf2);
                    List listSubList = listFilterNotNull.subList(iMax2, Math.min(listFilterNotNull.size(), c13ph3.LIZ() + iMax2));
                    if (c13ph3.LJII() == 1) {
                        selectFunc = new InterfaceC20045313Om() { // from class: X.13PI
                            @Override // X.InterfaceC20045313Om
                            public final Object apply(Object obj) {
                                SimVideoUrlModel simVideoUrlModel2 = (SimVideoUrlModel) obj;
                                if (simVideoUrlModel2 != null && simVideoUrlModel2.getBitRate() != null) {
                                    if (simVideoUrlModel2.getBitRate().size() == 1) {
                                        return simVideoUrlModel2.getBitRate().get(0);
                                    }
                                    return simVideoUrlModel2.getBitRate().get(simVideoUrlModel2.getBitRate().size() - 2);
                                }
                                return null;
                            }
                        };
                    }
                    long duration = (long) simVideoUrlModel.getDuration();
                    if (duration > 0) {
                        final SimVideoUrlModel simVideoUrlModelLIZIZ2 = C1232350i46.LIZ.LIZIZ();
                        PlayerCommand.Getter.PlayTimeSync command = PlayerCommand.Getter.PlayTimeSync.INSTANCE;
                        Intrinsics.checkNotNullParameter(command, "command");
                        ISimplifyPlayer iSimplifyPlayer = C13PJ.LIZ;
                        if (iSimplifyPlayer == null || (objExecCommand2 = iSimplifyPlayer.execCommand(command)) == null) {
                            objExecCommand2 = command.c;
                        }
                        Integer num = (Integer) objExecCommand2;
                        if (num == null || (iIntValue2 = num.intValue()) <= 0) {
                            iIntValue2 = 0;
                        }
                        Function1<SimVideoUrlModel, Long> function1 = new Function1<SimVideoUrlModel, Long>() { // from class: com.ss.android.ugc.aweme.simkit.impl.bitrateselector.BandwidthUtil$doGetBandwidthFactor$toReserveDuration$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x0058  */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ java.lang.Long invoke(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r13) {
                                /*
                                    r12 = this;
                                    com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r13 = (com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel) r13
                                    java.lang.String r0 = "video"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                                    double r7 = r13.getDuration()
                                    X.13PH r0 = X.C13PG.LIZ
                                    double r0 = r13.getDuration()
                                    long r3 = (long) r0
                                    X.13QU r0 = com.ss.android.ugc.playerkit.cache.ICacheManager.LIZ
                                    r0.getClass()
                                    com.ss.android.ugc.playerkit.cache.ICacheManager r1 = X.C13QU.LIZ()
                                    com.ss.android.ugc.playerkit.cache.ICacheManager$CacheMode r0 = X.C13PG.LIZJ
                                    X.13QJ r10 = r1.LIZLLL(r13, r0)
                                    float r0 = r10.LIZLLL()
                                    double r5 = (double) r0
                                    double r5 = r5 * r7
                                    long r1 = (long) r5
                                    com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r0 = r2
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
                                    r5 = 0
                                    if (r0 == 0) goto L3a
                                    int r0 = r3
                                    long r7 = (long) r0
                                    long r1 = r1 - r7
                                    long r1 = java.lang.Math.max(r5, r1)
                                L3a:
                                    long r7 = r10.LIZIZ()
                                    int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                                    r9 = 0
                                    r8 = 0
                                    if (r0 > 0) goto L7d
                                    X.13Om<com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate> r0 = r4
                                    java.lang.Object r0 = r0.apply(r13)
                                    com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r0 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r0
                                    if (r0 == 0) goto L5c
                                    int r0 = r0.getBitRate()
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                L56:
                                    if (r0 == 0) goto L5c
                                    int r8 = r0.intValue()
                                L5c:
                                    X.13PH r11 = X.C13PG.LIZ
                                    long r5 = r11.LJIIL()
                                    long r9 = r3 - r1
                                    long r7 = (long) r8
                                    long r9 = r9 * r7
                                    int r0 = r5
                                    long r7 = (long) r0
                                    long r9 = r9 / r7
                                    long r3 = r3 - r9
                                    long r7 = r11.LJIJI()
                                    long r1 = r1 - r7
                                    long r0 = java.lang.Math.min(r3, r1)
                                    long r0 = java.lang.Math.min(r5, r0)
                                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                                    return r0
                                L7d:
                                    boolean r0 = r13.hasValidDash()
                                    if (r0 == 0) goto Laf
                                    java.util.List r0 = r10.children()
                                    java.util.Iterator r6 = r0.iterator()
                                    r5 = 0
                                L8c:
                                    boolean r0 = r6.hasNext()
                                    if (r0 == 0) goto Laa
                                    java.lang.Object r0 = r6.next()
                                    X.13QJ r0 = (X.C13QJ) r0
                                    java.lang.String r0 = r0.key()
                                    java.lang.Integer r0 = X.C13QI.LIZ(r0)
                                    if (r0 == 0) goto La8
                                    int r0 = r0.intValue()
                                La6:
                                    int r5 = r5 + r0
                                    goto L8c
                                La8:
                                    r0 = 0
                                    goto La6
                                Laa:
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                                    goto L56
                                Laf:
                                    java.util.List r0 = r13.getBitRate()
                                    if (r0 == 0) goto L5c
                                    java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                                    if (r0 == 0) goto L5c
                                    java.util.Iterator r7 = r0.iterator()
                                Lbf:
                                    boolean r0 = r7.hasNext()
                                    if (r0 == 0) goto Le8
                                    java.lang.Object r6 = r7.next()
                                    r0 = r6
                                    com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r0 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r0
                                    java.lang.String r5 = r0.getUrlKey()
                                    java.lang.String r0 = r10.key()
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 == 0) goto Lbf
                                Lda:
                                    com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r6 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r6
                                    if (r6 == 0) goto L5c
                                    int r0 = r6.getBitRate()
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    goto L56
                                Le8:
                                    r6 = r9
                                    goto Lda
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.simkit.impl.bitrateselector.BandwidthUtil$doGetBandwidthFactor$toReserveDuration$1.invoke(java.lang.Object):java.lang.Object");
                            }
                        };
                        long jMin = Math.min(duration, c13ph3.LJIILIIL());
                        Iterator it3 = listSubList.iterator();
                        long jLongValue = 0;
                        while (it3.hasNext()) {
                            jLongValue += ((Number) function1.invoke(it3.next())).longValue();
                        }
                        fMax = 1 + ((jLongValue * 1.0f) / jMin);
                    }
                    if (LIZIZ(iIndexOf)) {
                        C13PH c13ph4 = LIZ;
                        fMax = Math.max(c13ph4.LJIILL(), Math.min(fMax, c13ph4.LJIIIZ()));
                    } else {
                        C13PH c13ph5 = LIZ;
                        fMax = Math.max(c13ph5.LJIILJJIL(), Math.min(fMax, c13ph5.LJIIIIZZ()));
                    }
                    C471160ISx c471160ISx = LIZIZ;
                    if (c471160ISx.LIZ() == 1) {
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = new SelectBitrateRecord(iIndexOf - iIndexOf2, fMax, i);
                        int iMax3 = Math.max(0, Math.min(iIndexOf2, iIndexOf));
                        final Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = iMax3 - iIndexOf2;
                        final List listSubList2 = listFilterNotNull.subList(iMax3, Math.min(listFilterNotNull.size(), c471160ISx.LIZJ() + iMax3));
                        PlayerCommand.Getter.PlayTimeSync command2 = PlayerCommand.Getter.PlayTimeSync.INSTANCE;
                        Intrinsics.checkNotNullParameter(command2, "command");
                        ISimplifyPlayer iSimplifyPlayer2 = C13PJ.LIZ;
                        if (iSimplifyPlayer2 == null || (objExecCommand = iSimplifyPlayer2.execCommand(command2)) == null) {
                            objExecCommand = command2.c;
                        }
                        Integer num2 = (Integer) objExecCommand;
                        if (num2 == null || (iIntValue = num2.intValue()) <= 0) {
                            iIntValue = 0;
                        }
                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = new LinkedHashMap();
                        Function1<SimVideoUrlModel, Unit> function12 = new Function1<SimVideoUrlModel, Unit>() { // from class: com.ss.android.ugc.aweme.simkit.impl.bitrateselector.BandwidthUtil$getBandwidthFactor$1$recordInputInfo$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SimVideoUrlModel simVideoUrlModel2) {
                                List<SimBitRate> bitRate;
                                int i2;
                                Integer numValueOf;
                                int iIntValue3;
                                int iIndexOf3;
                                List listFilterNotNull2;
                                Object next;
                                int iIntValue4;
                                int bitRate2;
                                int qualityType;
                                SimAudioBitrate next2;
                                String audioFileId;
                                String str;
                                SimVideoUrlModel video = simVideoUrlModel2;
                                Intrinsics.checkNotNullParameter(video, "video");
                                double duration2 = video.getDuration();
                                ICacheManager.LIZ.getClass();
                                C13QJ c13qjLIZLLL = C13QU.LIZ().LIZLLL(video, C13PG.LIZJ);
                                int iIndexOf4 = CollectionsKt___CollectionsKt.filterNotNull(listSubList2).indexOf(video) + intRef.element;
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = new ArrayList();
                                ArrayList arrayList5 = new ArrayList();
                                if (video.hasDashBitrateAndSelectAsMp4()) {
                                    bitRate = video.getRawBitRate();
                                } else {
                                    bitRate = video.getBitRate();
                                }
                                Iterator<SimBitRate> it4 = bitRate.iterator();
                                while (true) {
                                    int i3 = 0;
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    SimBitRate next3 = it4.next();
                                    if (next3 != null) {
                                        bitRate2 = next3.getBitRate();
                                    } else {
                                        bitRate2 = -1;
                                    }
                                    if (video.hasDashBitrateAndSelectAsMp4()) {
                                        C13PH c13ph6 = C13PG.LIZ;
                                        if (next3 != null && video.getAudioBitrate() != null && video.getAudioBitrate().size() != 0) {
                                            if (video.getAudioBitrate().size() == 1) {
                                                next2 = video.getAudioBitrate().get(0);
                                            } else {
                                                int audioBitrateSelectMode = PlayerSettingCenter.getAudioBitrateSelectMode((long) video.getDuration(), !video.hasDashBitrate());
                                                ArrayList arrayList6 = new ArrayList(video.getAudioBitrate());
                                                Collections.sort(arrayList6, new Comparator() { // from class: X.13Ol
                                                    @Override // java.util.Comparator
                                                    public final int compare(Object obj, Object obj2) {
                                                        return ((SimAudioBitrate) obj).getBitRate() - ((SimAudioBitrate) obj2).getBitRate();
                                                    }
                                                });
                                                if (audioBitrateSelectMode == 0) {
                                                    next2 = (SimAudioBitrate) arrayList6.get(0);
                                                } else if (audioBitrateSelectMode == 1) {
                                                    SimVideoExtra simVideoExtra = next3.getSimVideoExtra();
                                                    if (simVideoExtra != null) {
                                                        audioFileId = simVideoExtra.getAudioFileId();
                                                    } else {
                                                        audioFileId = null;
                                                    }
                                                    if (TextUtils.isEmpty(audioFileId)) {
                                                        next2 = (SimAudioBitrate) arrayList6.get(0);
                                                    } else {
                                                        Iterator<SimAudioBitrate> it5 = video.getAudioBitrate().iterator();
                                                        while (it5.hasNext()) {
                                                            next2 = it5.next();
                                                            C13RI audioMeta = next2.getAudioMeta();
                                                            if (audioMeta != null) {
                                                                str = audioMeta.LJIILJJIL;
                                                            } else {
                                                                str = null;
                                                            }
                                                            if (TextUtils.equals(audioFileId, str)) {
                                                                break;
                                                            }
                                                            i3 = 0;
                                                        }
                                                        next2 = (SimAudioBitrate) arrayList6.get(i3);
                                                    }
                                                } else {
                                                    next2 = (SimAudioBitrate) arrayList6.get(i3);
                                                }
                                            }
                                            if (next2 != null) {
                                                bitRate2 += next2.getBitRate();
                                            }
                                        }
                                    }
                                    arrayList4.add(Integer.valueOf(bitRate2));
                                    if (next3 != null) {
                                        qualityType = next3.getQualityType();
                                    } else {
                                        qualityType = -1;
                                    }
                                    arrayList3.add(Integer.valueOf(qualityType));
                                    arrayList5.add(0L);
                                }
                                String sourceId3 = video.getSourceId();
                                Intrinsics.checkNotNullExpressionValue(sourceId3, "getSourceId(...)");
                                SelectBitrateInput selectBitrateInput = new SelectBitrateInput(sourceId3, arrayList5, arrayList4, arrayList3);
                                if (video.hasValidDash()) {
                                    selectBitrateInput.setVideo_format("dash");
                                }
                                objectRef2.element.put(String.valueOf(iIndexOf4), selectBitrateInput);
                                selectBitrateInput.setVideo_dur(duration2);
                                if (Intrinsics.areEqual(simVideoUrlModelLIZIZ, video)) {
                                    i2 = iIntValue;
                                } else {
                                    i2 = 0;
                                }
                                selectBitrateInput.setPlayed_dur(i2);
                                if (c13qjLIZLLL.LIZIZ() > 0) {
                                    if (video.hasValidDash()) {
                                        Iterator<T> it6 = c13qjLIZLLL.children().iterator();
                                        int i4 = 0;
                                        while (it6.hasNext()) {
                                            Integer numLIZ = C13QI.LIZ(((C13QJ) it6.next()).key());
                                            if (numLIZ != null) {
                                                iIntValue4 = numLIZ.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            i4 += iIntValue4;
                                        }
                                        numValueOf = Integer.valueOf(i4);
                                    } else {
                                        List<SimBitRate> bitRate3 = video.getBitRate();
                                        if (bitRate3 != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(bitRate3)) != null) {
                                            Iterator it7 = listFilterNotNull2.iterator();
                                            while (true) {
                                                if (it7.hasNext()) {
                                                    next = it7.next();
                                                    if (Intrinsics.areEqual(((SimBitRate) next).getUrlKey(), c13qjLIZLLL.key())) {
                                                        break;
                                                    }
                                                } else {
                                                    next = null;
                                                    break;
                                                }
                                            }
                                            SimBitRate simBitRate = (SimBitRate) next;
                                            if (simBitRate != null) {
                                                numValueOf = Integer.valueOf(simBitRate.getBitRate());
                                            }
                                        }
                                        objectRef.element.setPlaylist(objectRef2.element);
                                        return Unit.INSTANCE;
                                    }
                                } else {
                                    numValueOf = 0;
                                }
                                if (numValueOf != null && (iIntValue3 = numValueOf.intValue()) > 0 && (iIndexOf3 = arrayList4.indexOf(Integer.valueOf(iIntValue3))) > -1 && iIndexOf3 < arrayList5.size()) {
                                    arrayList5.set(iIndexOf3, Long.valueOf(c13qjLIZLLL.LIZIZ()));
                                }
                                objectRef.element.setPlaylist(objectRef2.element);
                                return Unit.INSTANCE;
                            }
                        };
                        Iterator it4 = CollectionsKt___CollectionsKt.filterNotNull(listSubList2).iterator();
                        while (it4.hasNext()) {
                            function12.invoke(it4.next());
                        }
                        SessionManager sessionManager = SessionManager.LJJIIZ;
                        String sourceId3 = simVideoUrlModel.getSourceId();
                        T t2 = objectRef.element;
                        synchronized (sessionManager) {
                            if (!TextUtils.isEmpty(sourceId3) && t2 != 0) {
                                List<SelectBitrateRecord> arrayList3 = sessionManager.LJIJ.get(sourceId3);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList<>();
                                    sessionManager.LJIJ.put(sourceId3, arrayList3);
                                }
                                arrayList3.add(t2);
                            }
                        }
                    }
                }
            }
        }
        SessionManager sessionManager2 = SessionManager.LJJIIZ;
        if (simVideoUrlModel != null) {
            sourceId2 = simVideoUrlModel.getSourceId();
        } else {
            sourceId2 = null;
        }
        sessionManager2.LJIJJLI(fMax, sourceId2);
        if (simVideoUrlModel == null) {
            return i;
        }
        Iterable iterableFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(C1232350i46.LIZ.LJ(simVideoUrlModel.getSourceId()));
        if (iterableFilterNotNull == null) {
            iterableFilterNotNull = new ArrayList();
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableFilterNotNull, 10));
        Iterator it5 = iterableFilterNotNull.iterator();
        while (it5.hasNext()) {
            arrayList4.add(((SimVideoUrlModel) it5.next()).getSourceId());
        }
        int i2 = (int) (fMax * i);
        if (LIZIZ(arrayList4.indexOf(simVideoUrlModel.getSourceId()))) {
            C13PH c13ph6 = LIZ;
            return Math.max(c13ph6.LJ() * 8192, Math.min(i2, c13ph6.LIZJ() * 8192));
        }
        C13PH c13ph7 = LIZ;
        return Math.max(c13ph7.LJFF() * 8192, Math.min(i2, c13ph7.LIZLLL() * 8192));
    }
}
