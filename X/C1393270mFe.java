package X;

import O.O;
import Y.AComparatorS810S0100000_29;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtra;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393270mFe {
    public static final Keva LJ;
    public final BeautyFilterConfig LIZ;
    public final Gson LIZIZ;
    public final LikeSetArrayList<C1393710mGM> LIZJ;
    public BeautyCategoryGender LIZLLL;

    static {
        Keva repo = Keva.getRepo("ulike_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LJ = repo;
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.getSequenceKey());
        sb.append(this.LIZLLL.getFlag());
        sb.append("_key_beauty_sequence");
        return StringBuilderCache.release(sb);
    }

    public final List<C1393710mGM> LIZIZ() {
        String string = LJ.getString(LIZ(), null);
        BeautyLog.LIZIZ(O.C("get sequence: ", string));
        try {
            return (List) this.LIZIZ.fromJson(string, new TypeToken<List<C1393710mGM>>() { // from class: X.0mGm
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.bea.man.bea12", "gbeaseqfloc", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final synchronized void LIZJ() {
        this.LIZJ.clear();
        List<C1393710mGM> listLIZIZ = LIZIZ();
        if (listLIZIZ != null) {
            BeautyLog beautyLog = BeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init sequence: ");
            sb.append(listLIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            beautyLog.getClass();
            BeautyLog.LIZIZ(strRelease);
            this.LIZJ.addAll(CollectionsKt___CollectionsKt.filterNotNull(listLIZIZ));
        }
    }

    public final void LIZLLL() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            arrayList.addAll(this.LIZJ);
        }
        String json = GsonProtectorUtils.toJson(this.LIZIZ, arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save sequence:");
        sb.append(json);
        String strRelease = StringBuilderCache.release(sb);
        beautyLog.getClass();
        BeautyLog.LIZIZ(strRelease);
        LJ.storeString(LIZ(), json);
    }

    public C1393270mFe(BeautyFilterConfig beautyFilterConfig, Gson gson) {
        Intrinsics.checkNotNullParameter(beautyFilterConfig, "beautyFilterConfig");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = beautyFilterConfig;
        this.LIZIZ = gson;
        this.LIZJ = new LikeSetArrayList<>();
        this.LIZLLL = BeautyCategoryGender.FEMALE;
        LIZJ();
    }

    public final synchronized void LJ(List<ComposerBeauty> list, Function1<? super ComposerBeauty, Boolean> isNoneOrZeroRes) {
        ComposerBeauty next;
        ComposerBeauty next2;
        ComposerBeauty next3;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(isNoneOrZeroRes, "isNoneOrZeroRes");
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sort sequence: ");
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        beautyLog.getClass();
        BeautyLog.LIZIZ(strRelease);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS810S0100000_29(this, 1));
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        while (true) {
            C1393710mGM c1393710mGM = null;
            if (!it.hasNext()) {
                break;
            }
            ComposerBeauty composerBeauty = (ComposerBeauty) it.next();
            if (isNoneOrZeroRes.invoke(composerBeauty).booleanValue()) {
                Iterator<C1393710mGM> it2 = this.LIZJ.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    C1393710mGM next4 = it2.next();
                    if (Intrinsics.areEqual(composerBeauty.getEffect().getEffectId(), next4.LIZ)) {
                        c1393710mGM = next4;
                        break;
                    }
                }
                if (c1393710mGM == null) {
                    it.remove();
                }
            }
        }
        int iIndexOf = this.LIZJ.indexOf(new C1393710mGM("EFFECT_ID_TYPE_FILTER", 2));
        if (iIndexOf >= 0 && iIndexOf < this.LIZJ.size()) {
            ComposerBeauty composerBeauty2 = new ComposerBeauty(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null), new ComposerBeautyExtra("0", "0", null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, false, false, 0, null, null, null), new ComposerBeautyExtraBeautify(null, null), "", false, false, null, null, null, null, false, false, false, 0, 0, true, false, false, -1, 0, 1, new BeautyCategoryExtra(ProfileManager.VERSION, false, false, BeautyCategoryGender.MALE.getFlag(), false, false, false, "", "", "", new ArrayList(), "", false), false);
            composerBeauty2.getEffect().setEffectId("EFFECT_ID_TYPE_FILTER");
            if (iIndexOf == this.LIZJ.size() - 1) {
                arrayList.add(composerBeauty2);
            } else {
                boolean z = false;
                if (iIndexOf == 0) {
                    int size = this.LIZJ.size();
                    int i = 1;
                    while (true) {
                        if (i < size) {
                            if (z) {
                                break;
                            }
                            C1393710mGM c1393710mGM2 = this.LIZJ.get(i);
                            Intrinsics.checkNotNullExpressionValue(c1393710mGM2, "get(...)");
                            C1393710mGM c1393710mGM3 = c1393710mGM2;
                            Iterator<ComposerBeauty> it3 = list.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next3 = it3.next();
                                    if (Intrinsics.areEqual(next3.getEffect().getEffectId(), c1393710mGM3.LIZ)) {
                                        break;
                                    }
                                } else {
                                    next3 = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty3 = next3;
                            if (composerBeauty3 != null) {
                                arrayList.add(arrayList.indexOf(composerBeauty3), composerBeauty2);
                                z = true;
                            }
                            i++;
                        } else if (!z) {
                            arrayList.add(composerBeauty2);
                        }
                    }
                } else {
                    int i2 = iIndexOf - 1;
                    while (true) {
                        if (i2 < 1) {
                            if (z) {
                                break;
                            }
                            C1393710mGM c1393710mGM4 = this.LIZJ.get(i2);
                            Intrinsics.checkNotNullExpressionValue(c1393710mGM4, "get(...)");
                            C1393710mGM c1393710mGM5 = c1393710mGM4;
                            Iterator<ComposerBeauty> it4 = list.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    next2 = it4.next();
                                    if (Intrinsics.areEqual(next2.getEffect().getEffectId(), c1393710mGM5.LIZ)) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty4 = next2;
                            if (composerBeauty4 != null) {
                                arrayList.add(arrayList.indexOf(composerBeauty4) + 1, composerBeauty2);
                                z = true;
                            }
                            i2++;
                        } else if (!z) {
                            int i3 = iIndexOf + 1;
                            int size2 = this.LIZJ.size();
                            while (true) {
                                if (i3 < size2) {
                                    if (z) {
                                        break;
                                    }
                                    C1393710mGM c1393710mGM6 = this.LIZJ.get(i3);
                                    Intrinsics.checkNotNullExpressionValue(c1393710mGM6, "get(...)");
                                    C1393710mGM c1393710mGM7 = c1393710mGM6;
                                    Iterator<ComposerBeauty> it5 = list.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            next = it5.next();
                                            if (Intrinsics.areEqual(next.getEffect().getEffectId(), c1393710mGM7.LIZ)) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    ComposerBeauty composerBeauty5 = next;
                                    if (composerBeauty5 != null) {
                                        arrayList.add(arrayList.indexOf(composerBeauty5), composerBeauty2);
                                        z = true;
                                    }
                                    i3++;
                                } else if (!z) {
                                    arrayList.add(composerBeauty2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
