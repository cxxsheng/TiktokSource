package X;

import Y.AComparatorS70S0000000_17;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.shortvideo.infini.SimpleNLETrackSlotData;
import com.ss.android.ugc.aweme.sticker.experiment.StickerIconOptimizeConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectSourceType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0SRQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRQ {
    public static final void LIZ(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParam("is_advanced_edit", 1);
    }

    public static final boolean LIZJ(InfiniWindowsPreviewApi infiniWindowsPreviewApi) {
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "<this>");
        long j = 1000;
        if ((infiniWindowsPreviewApi.Op0() / j) - (infiniWindowsPreviewApi.fc1() / j) >= 100) {
            return true;
        }
        return false;
    }

    public static final ADVEditorEffectSourceType LJII(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        Iterator<T> it = effect.getTypes().iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ADVEditorEffectSourceType aDVEditorEffectSourceType = ADVEditorEffectSourceType.PREFAB_EFFECT;
            if (Intrinsics.areEqual(lowerCase, aDVEditorEffectSourceType.getSource())) {
                return aDVEditorEffectSourceType;
            }
            ADVEditorEffectSourceType aDVEditorEffectSourceType2 = ADVEditorEffectSourceType.AMAZING_FEATURE;
            if (Intrinsics.areEqual(lowerCase, aDVEditorEffectSourceType2.getSource())) {
                return aDVEditorEffectSourceType2;
            }
        }
        return ADVEditorEffectSourceType.UNKNOWN;
    }

    public static final boolean LIZLLL(InfiniWindowsPreviewApi infiniWindowsPreviewApi) {
        int i;
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "<this>");
        ADVEditorSupportEffect.LIZ.getClass();
        int iLJI = ADVEditorSupportEffect.LIZ().LJI();
        List<C712040Rpf> effectList = infiniWindowsPreviewApi.r5().getEditor().LJI().getEffectList();
        if ((effectList instanceof Collection) && effectList.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = effectList.iterator();
            i = 0;
            while (it.hasNext()) {
                if ((it.next() instanceof C712050Rpg) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i < iLJI) {
            return false;
        }
        return true;
    }

    public static final ADVEditorEffectApplyType LJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String extra = effect.getExtra();
        if (extra != null && extra.length() != 0) {
            try {
                int iOptInt = new JSONObject(extra).optInt("effectType", -1);
                for (ADVEditorEffectApplyType aDVEditorEffectApplyType : ADVEditorEffectApplyType.values()) {
                    if (aDVEditorEffectApplyType.getType() == iOptInt) {
                        return aDVEditorEffectApplyType;
                    }
                }
                return ADVEditorEffectApplyType.UNKNOWN;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.ef.ADVEditorEffectExtKt", "getEffectApplyType", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C718060RzN.LIZIZ, e);
                return ADVEditorEffectApplyType.UNKNOWN;
            }
        }
        return ADVEditorEffectApplyType.UNKNOWN;
    }

    public static final boolean LJIIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        System.currentTimeMillis();
        boolean zBooleanValue = false;
        try {
            File file = null;
            Iterator<File> it = FilesKt__FileTreeWalkKt.walk$default(C1898770zOy.LIZ(effect.getUnzipPath(), false), null, 1, null).maxDepth(1).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                File next = it.next();
                File file2 = next;
                if (file2.isFile() && Intrinsics.areEqual(file2.getName(), "ee_feature.json")) {
                    file = next;
                    break;
                }
            }
            File file3 = file;
            if (file3 != null) {
                Map map = (Map) CukaieManifest.LJ().fromJson((Reader) new FileReader(file3.getAbsolutePath()), Map.class);
                Intrinsics.checkNotNull(map);
                Object obj = map.get("use_draft_scene");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) obj).booleanValue();
            }
        } finally {
            try {
                return zBooleanValue;
            } finally {
            }
        }
        return zBooleanValue;
    }

    public static final void LIZIZ(CreationData creationData, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        LIZ(eventMapBuilder);
    }

    public static final List LJIIJJI(long j, String str, Set set) {
        List<SimpleNLETrackSlotData> listSortedWith;
        long jLongValue;
        long jLongValue2;
        ArrayList arrayList = new ArrayList();
        if (set.isEmpty()) {
            return arrayList;
        }
        if (str != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set) {
                if (!Intrinsics.areEqual(((SimpleNLETrackSlotData) obj).getUuid(), str)) {
                    arrayList2.add(obj);
                }
            }
            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS70S0000000_17(14));
        } else {
            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(set, new AComparatorS70S0000000_17(15));
        }
        C0SRV c0srv = new C0SRV(0L, false);
        arrayList.add(c0srv);
        for (SimpleNLETrackSlotData simpleNLETrackSlotData : listSortedWith) {
            Long startTime = simpleNLETrackSlotData.getStartTime();
            if (startTime != null) {
                jLongValue = startTime.longValue();
            } else {
                jLongValue = 0;
            }
            C0SRV c0srv2 = new C0SRV(jLongValue, true);
            arrayList.add(c0srv2);
            Long endTime = simpleNLETrackSlotData.getEndTime();
            if (endTime != null) {
                jLongValue2 = endTime.longValue();
            } else {
                jLongValue2 = 0;
            }
            C0SRV c0srv3 = new C0SRV(jLongValue2, false);
            arrayList.add(c0srv3);
            c0srv.LIZJ = c0srv2;
            c0srv2.LIZJ = c0srv3;
            c0srv = c0srv3;
        }
        C0SRV c0srv4 = new C0SRV(j, false);
        arrayList.add(c0srv4);
        c0srv.LIZJ = c0srv4;
        return arrayList;
    }

    public static final C1826370xWC LJ(AppCompatActivity activity, CreationData creationData, int i) throws Resources.NotFoundException {
        int i2;
        int i3;
        float f;
        float fDip2Px;
        float fDip2Px2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        boolean zLIZ = CameraUIUnifyV1.LIZ();
        float f2 = 44;
        int iLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf((i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        if (zLIZ) {
            i2 = R.color.white;
        } else {
            i2 = R.color.__res_0x7f061ab5;
        }
        int i4 = R.color.__res_0x7f061c3a;
        if (zLIZ) {
            i3 = R.color.__res_0x7f061c3a;
            i4 = R.color.__res_0x7f0623b4;
        } else {
            i3 = R.color.__res_0x7f061c03;
        }
        if (zLIZ) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        C1825290xUS c1825290xUS = new C1825290xUS(5, new C1827240xXb(i2, 8.0f, 12.0f, 2, 0.0f, 0.0f, true, true, 0.0f, 0, 0, 4, 16, i3, i4, zLIZ, f, true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), R.color.__res_0x7f061bec, true, true, true, 0, StickerIconOptimizeConfig.LIZ(), true, AFLambdaS315S0000000_17.get$arr$(254), false, false, false, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f0602e5)), 3801057, 1514728), false, 14086);
        if (C422910GbO.LIZ()) {
            fDip2Px = UIUtils.dip2Px(activity, 12.0f);
        } else {
            fDip2Px = 0.0f;
        }
        if (C422910GbO.LIZ()) {
            fDip2Px2 = UIUtils.dip2Px(activity, 12.0f);
        } else {
            fDip2Px2 = 0.0f;
        }
        return new C1826370xWC(0, 0, null, iLIZ, 0, false, 0, 150L, new C1826360xWB(null, null, R.color.__res_0x7f061bec, R.color.__res_0x7f061bea, R.color.__res_0x7f061bed, null, null, fDip2Px, fDip2Px2, false, false, 1946107678), c1825290xUS, true, false, 0.0f, 976175);
    }

    public static final C712050Rpg LJFF(Effect effect, long j, long j2, CreationData creationData) {
        String unzipPath;
        String effectId;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        C712050Rpg c712050Rpg = new C712050Rpg();
        String name = effect.getName();
        Intrinsics.checkNotNullParameter(name, "<set-?>");
        c712050Rpg.LIZ = name;
        long j3 = 1000;
        c712050Rpg.LIZJ = j / j3;
        c712050Rpg.LIZLLL = j2 / j3;
        c712050Rpg.LJ = effect.getUnzipPath();
        String extra = effect.getExtra();
        String str = "";
        if (extra == null) {
            extra = "";
        }
        c712050Rpg.LJFF = extra;
        c712050Rpg.LJI = effect.getEffectId();
        c712050Rpg.LJIIL = C2268221DjV.LIZ().LJJIJL().LIZIZ(creationData.getEditContextModel().getCreationId(), DraftResourceType.ROOT);
        c712050Rpg.LJIILIIL = true;
        c712050Rpg.LJIIJJI = Boolean.TRUE;
        ADVEditorEffectSourceType aDVEditorEffectSourceTypeLJII = LJII(effect);
        if (aDVEditorEffectSourceTypeLJII == ADVEditorEffectSourceType.PREFAB_EFFECT) {
            c712050Rpg.LJIILL = 1;
        } else if (aDVEditorEffectSourceTypeLJII == ADVEditorEffectSourceType.AMAZING_FEATURE) {
            c712050Rpg.LJIILL = 2;
        }
        String name2 = null;
        if (!LJIIJ(effect)) {
            c712050Rpg.LJIJ = null;
            c712050Rpg.LJIIZILJ = null;
            c712050Rpg.LJIILLIIL = null;
        } else {
            C0SRW.I1.getClass();
            Effect effect2 = C0SRX.LIZIZ;
            if (effect2 != null) {
                unzipPath = effect2.getUnzipPath();
            } else {
                unzipPath = null;
            }
            c712050Rpg.LJIJ = unzipPath;
            Effect effect3 = C0SRX.LIZIZ;
            if (effect3 != null) {
                effectId = effect3.getEffectId();
            } else {
                effectId = null;
            }
            c712050Rpg.LJIIZILJ = effectId;
            Effect effect4 = C0SRX.LIZIZ;
            if (effect4 != null) {
                name2 = effect4.getName();
            }
            c712050Rpg.LJIILLIIL = name2;
        }
        String extra2 = effect.getExtra();
        if (extra2 == null) {
            extra2 = "";
        }
        C0SRS c0srsLIZ = C0SRU.LIZ(extra2);
        if (c0srsLIZ != null) {
            c712050Rpg.LJIIIIZZ = c0srsLIZ.LIZIZ();
            c712050Rpg.LJIIJ = c0srsLIZ.LIZJ();
            String strLIZ = c0srsLIZ.LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            c712050Rpg.LJIIIZ = str;
        }
        return c712050Rpg;
    }

    public static final boolean LJIIIIZZ(InfiniWindowsPreviewApi infiniWindowsPreviewApi, long j, long j2, String str) {
        ArrayList arrayList;
        int size;
        long j3;
        List<Set<SimpleNLETrackSlotData>> list;
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "<this>");
        ADVEditorSupportEffect.LIZ.getClass();
        int iLIZJ = ADVEditorSupportEffect.LIZJ();
        EditMode editMode = EditMode.EFFECT;
        Intrinsics.checkNotNullParameter(editMode, "editMode");
        Map<EditMode, List<Set<SimpleNLETrackSlotData>>> trackPanelSlotPositionDataV2 = infiniWindowsPreviewApi.r5().getData().getAdvanceEditorData().getTrackPanelSlotPositionDataV2();
        if (trackPanelSlotPositionDataV2 != null && (list = trackPanelSlotPositionDataV2.get(editMode)) != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((Set) obj).isEmpty()) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            arrayList = null;
            size = 0;
        }
        if (size >= iLIZJ) {
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((ArrayList) LJIIJJI(infiniWindowsPreviewApi.Op0(), str, (Set) it.next())).iterator();
                    while (it2.hasNext()) {
                        C0SRV c0srv = (C0SRV) it2.next();
                        if (!c0srv.LIZIZ && c0srv.LIZ <= j) {
                            C0SRV c0srv2 = c0srv.LIZJ;
                            if (c0srv2 != null) {
                                j3 = c0srv2.LIZ;
                            } else {
                                j3 = 0;
                            }
                            if (j2 <= j3) {
                            }
                        }
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
