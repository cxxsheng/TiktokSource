package X;

import Y.AConsumerS102S0100000_15;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.BuoyMaterial;
import com.bytedance.android.livesdkapi.depend.message.FeedbackMaterial;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS140S1100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Pr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C661970Pr6 implements InterfaceC661320Pq3 {
    public MidiSkinDressInfo LIZ;
    public final Map<String, BitmapDrawable> LIZIZ;
    public final Map<String, Bitmap> LIZJ;
    public final CompositeDisposable LIZLLL;
    public final List<Drawable> LJ;
    public final List<Drawable> LJFF;
    public final List<Drawable> LJI;
    public final List<Bitmap> LJII;
    public final List<Bitmap> LJIIIIZZ;
    public final List<Bitmap> LJIIIZ;

    @Override // X.InterfaceC661320Pq3
    public final int LIZJ() {
        return 0;
    }

    @Override // X.InterfaceC661320Pq3
    public int LJLLJ() {
        return 100;
    }

    @Override // X.InterfaceC661320Pq3
    public boolean LJZI() {
        return false;
    }

    @Override // X.InterfaceC661320Pq3
    public boolean LLF() {
        return false;
    }

    @Override // X.InterfaceC661320Pq3
    public final int LLFF() {
        return 4;
    }

    @Override // X.InterfaceC661320Pq3
    public final void LLFII() {
    }

    @Override // X.InterfaceC661320Pq3
    public final MidiSkinDressInfo LJLLILLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC661320Pq3
    public final int LJLLLL() {
        return C668970Q5s.LJIJJLI();
    }

    @Override // X.InterfaceC661320Pq3
    public final int LL() {
        return C1621630sBy.LJ(R.color.__res_0x7f062039);
    }

    @Override // X.InterfaceC661320Pq3
    public final IImageModel LLFFF() {
        MidiSkinDressInfo midiSkinDressInfo;
        MidiSkinMaterial material;
        BackgroundMaterial bg;
        if (!LIZ() || (midiSkinDressInfo = this.LIZ) == null || (material = midiSkinDressInfo.getMaterial()) == null || (bg = material.getBg()) == null) {
            return null;
        }
        return bg.getBuoyAreaBg();
    }

    @Override // X.InterfaceC661320Pq3
    public final void clear() {
        ((LinkedHashMap) this.LIZIZ).clear();
        ((LinkedHashMap) this.LIZJ).clear();
        this.LIZLLL.dispose();
    }

    public final boolean LIZ() {
        String dressId;
        MidiSkinDressInfo midiSkinDressInfo = this.LIZ;
        String dressId2 = null;
        if (midiSkinDressInfo != null) {
            dressId = midiSkinDressInfo.getDressId();
        } else {
            dressId = null;
        }
        if (!TextUtils.isEmpty(dressId)) {
            MidiSkinDressInfo midiSkinDressInfo2 = this.LIZ;
            if (midiSkinDressInfo2 != null) {
                dressId2 = midiSkinDressInfo2.getDressId();
            }
            if (!Intrinsics.areEqual(dressId2, "0")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC661320Pq3
    public final Pair<String, String> LJLLLLLL() {
        String toneLineStart;
        String toneLineEnd;
        MidiSkinMaterial material;
        BackgroundMaterial bg;
        MidiSkinMaterial material2;
        BackgroundMaterial bg2;
        if (LIZ()) {
            MidiSkinDressInfo midiSkinDressInfo = this.LIZ;
            toneLineEnd = null;
            if (midiSkinDressInfo != null && (material2 = midiSkinDressInfo.getMaterial()) != null && (bg2 = material2.getBg()) != null) {
                toneLineStart = bg2.getToneLineStart();
            } else {
                toneLineStart = null;
            }
            MidiSkinDressInfo midiSkinDressInfo2 = this.LIZ;
            if (midiSkinDressInfo2 != null && (material = midiSkinDressInfo2.getMaterial()) != null && (bg = material.getBg()) != null) {
                toneLineEnd = bg.getToneLineEnd();
            }
        } else {
            toneLineStart = "#FF4BE8";
            toneLineEnd = "#FF386B";
        }
        return TuplesKt.to(toneLineStart, toneLineEnd);
    }

    @Override // X.InterfaceC661320Pq3
    public final String LJZL() {
        MidiSkinDressInfo midiSkinDressInfo;
        MidiSkinMaterial material;
        FeedbackMaterial feedback;
        IImageModel advanPerfectBg;
        List<String> urls;
        String str;
        if (!LIZ() || (midiSkinDressInfo = this.LIZ) == null || (material = midiSkinDressInfo.getMaterial()) == null || (feedback = material.getFeedback()) == null || (advanPerfectBg = feedback.getAdvanPerfectBg()) == null || (urls = advanPerfectBg.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.first((List) urls)) == null) {
            return C661980Pr7.LIZ;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C661970Pr6() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.LIZJ = linkedHashMap2;
        this.LIZLLL = new CompositeDisposable();
        ArrayList arrayList = new ArrayList();
        this.LJFF = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.LJIIIIZZ = arrayList2;
        this.LJ = CollectionsKt__CollectionsJVMKt.listOf(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0));
        Object objLJIIJJI = linkedHashMap.get("advan_scatter_deco_a");
        objLJIIJJI = objLJIIJJI == null ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3) : objLJIIJJI;
        Object objLJIIJJI2 = linkedHashMap.get("advan_scatter_deco_b");
        objLJIIJJI2 = objLJIIJJI2 == null ? C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4) : objLJIIJJI2;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2), objLJIIJJI, objLJIIJJI2, objLJIIJJI, objLJIIJJI2, objLJIIJJI, objLJIIJJI2});
        arrayList.clear();
        arrayList.addAll(listListOf);
        Object objDecodeResource = linkedHashMap2.get("advan_scatter_deco_a");
        objDecodeResource = objDecodeResource == null ? BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de3) : objDecodeResource;
        Object objDecodeResource2 = linkedHashMap2.get("advan_scatter_deco_b");
        objDecodeResource2 = objDecodeResource2 == null ? BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de4) : objDecodeResource2;
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Bitmap[]{BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de1), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de2), objDecodeResource, objDecodeResource2, objDecodeResource, objDecodeResource2, objDecodeResource, objDecodeResource2});
        arrayList2.clear();
        arrayList2.addAll(listListOf2);
        this.LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2)});
        this.LJII = CollectionsKt__CollectionsJVMKt.listOf(BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0));
        this.LJIIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Bitmap[]{BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de1), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de2)});
    }

    @Override // X.InterfaceC661320Pq3
    public final void LJLLI(MidiSkinDressInfo midiSkinDressInfo) {
        IImageModel advanScatterDecoA;
        MidiSkinMaterial material;
        BuoyMaterial buoy;
        MidiSkinMaterial material2;
        BuoyMaterial buoy2;
        this.LIZ = midiSkinDressInfo;
        if (LIZ()) {
            IImageModel advanScatterDecoB = null;
            if (midiSkinDressInfo != null && (material2 = midiSkinDressInfo.getMaterial()) != null && (buoy2 = material2.getBuoy()) != null) {
                advanScatterDecoA = buoy2.getAdvanScatterDecoA();
            } else {
                advanScatterDecoA = null;
            }
            LIZIZ(advanScatterDecoA, "advan_scatter_deco_a");
            if (midiSkinDressInfo != null && (material = midiSkinDressInfo.getMaterial()) != null && (buoy = material.getBuoy()) != null) {
                advanScatterDecoB = buoy.getAdvanScatterDecoB();
            }
            LIZIZ(advanScatterDecoB, "advan_scatter_deco_b");
            return;
        }
        ((LinkedHashMap) this.LIZJ).clear();
        ((LinkedHashMap) this.LIZIZ).clear();
    }

    @Override // X.InterfaceC661320Pq3
    public final List<Drawable> LJLLL(Integer num, boolean z) {
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                if (num.intValue() == 3) {
                    if (z) {
                        return this.LJFF;
                    }
                    return this.LJI;
                }
            } else {
                return this.LJ;
            }
        }
        return this.LJ;
    }

    @Override // X.InterfaceC661320Pq3
    public final List<Bitmap> LJZ(Integer num, boolean z) {
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                if (num.intValue() == 3) {
                    if (z) {
                        return this.LJIIIIZZ;
                    }
                    return this.LJIIIZ;
                }
            } else {
                return this.LJII;
            }
        }
        return this.LJII;
    }

    public final void LIZIZ(IImageModel iImageModel, String str) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            if (iImageModel != null && !iImageModel.isValid()) {
                return;
            }
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS140S1100000_15(this, str, 3), 56), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(53), 56)), this.LIZLLL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC661320Pq3
    public final List<Drawable> LJLZ(Integer num, boolean z) {
        if (num != null) {
            if (num.intValue() != 1) {
                if (num != null) {
                    if (num.intValue() != 2) {
                        if (num.intValue() == 3) {
                            if (z) {
                                Object objLJIIJJI = ((LinkedHashMap) this.LIZIZ).get("advan_scatter_deco_a");
                                if (objLJIIJJI == null) {
                                    objLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3);
                                }
                                Object objLJIIJJI2 = ((LinkedHashMap) this.LIZIZ).get("advan_scatter_deco_b");
                                if (objLJIIJJI2 == null) {
                                    objLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4);
                                }
                                return CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2), objLJIIJJI, objLJIIJJI2, objLJIIJJI, objLJIIJJI2, objLJIIJJI, objLJIIJJI2});
                            }
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2)});
                        }
                    }
                }
            }
            return CollectionsKt__CollectionsJVMKt.listOf(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0));
    }

    @Override // X.InterfaceC661320Pq3
    public final String LLD(int i, boolean z) {
        MidiSkinMaterial material;
        FeedbackMaterial feedback;
        IImageModel nice;
        List<String> urls;
        MidiSkinMaterial material2;
        FeedbackMaterial feedback2;
        IImageModel good;
        List<String> urls2;
        MidiSkinMaterial material3;
        FeedbackMaterial feedback3;
        IImageModel perfect;
        List<String> urls3;
        MidiSkinMaterial material4;
        FeedbackMaterial feedback4;
        IImageModel advanPerfectTx;
        List<String> urls4;
        boolean zLIZ = LIZ();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                if (z) {
                    if (zLIZ) {
                        MidiSkinDressInfo midiSkinDressInfo = this.LIZ;
                        if (midiSkinDressInfo == null || (material4 = midiSkinDressInfo.getMaterial()) == null || (feedback4 = material4.getFeedback()) == null || (advanPerfectTx = feedback4.getAdvanPerfectTx()) == null || (urls4 = advanPerfectTx.getUrls()) == null) {
                            return null;
                        }
                        return (String) CollectionsKt___CollectionsKt.first((List) urls4);
                    }
                    String str = C661980Pr7.LIZ;
                    return C661980Pr7.LIZJ;
                }
                if (zLIZ) {
                    MidiSkinDressInfo midiSkinDressInfo2 = this.LIZ;
                    if (midiSkinDressInfo2 == null || (material3 = midiSkinDressInfo2.getMaterial()) == null || (feedback3 = material3.getFeedback()) == null || (perfect = feedback3.getPerfect()) == null || (urls3 = perfect.getUrls()) == null) {
                        return null;
                    }
                    return (String) CollectionsKt___CollectionsKt.first((List) urls3);
                }
                String str2 = C661980Pr7.LIZ;
                return C661980Pr7.LJI;
            }
            if (zLIZ) {
                MidiSkinDressInfo midiSkinDressInfo3 = this.LIZ;
                if (midiSkinDressInfo3 == null || (material2 = midiSkinDressInfo3.getMaterial()) == null || (feedback2 = material2.getFeedback()) == null || (good = feedback2.getGood()) == null || (urls2 = good.getUrls()) == null) {
                    return null;
                }
                return (String) CollectionsKt___CollectionsKt.first((List) urls2);
            }
            String str3 = C661980Pr7.LIZ;
            return C661980Pr7.LJFF;
        }
        if (zLIZ) {
            MidiSkinDressInfo midiSkinDressInfo4 = this.LIZ;
            if (midiSkinDressInfo4 == null || (material = midiSkinDressInfo4.getMaterial()) == null || (feedback = material.getFeedback()) == null || (nice = feedback.getNice()) == null || (urls = nice.getUrls()) == null) {
                return null;
            }
            return (String) CollectionsKt___CollectionsKt.first((List) urls);
        }
        String str4 = C661980Pr7.LIZ;
        return C661980Pr7.LJ;
    }
}
