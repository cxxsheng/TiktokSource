package X;

import Y.AConsumerS102S0100000_15;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.BuoyMaterial;
import com.bytedance.android.livesdkapi.depend.message.FeedbackMaterial;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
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

/* renamed from: X.0Pr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661940Pr3 implements InterfaceC661320Pq3 {
    public MidiSkinDressInfo LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public final Map<String, Drawable> LIZJ = new LinkedHashMap();
    public final List<Drawable> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0));
    public final List<Drawable> LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4)});
    public final List<Drawable> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2)});
    public final List<Bitmap> LJI = CollectionsKt__CollectionsJVMKt.listOf(BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0));
    public final List<Bitmap> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new Bitmap[]{BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de1), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de2), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de3), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de4), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de3), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de4), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de3), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de4)});
    public final List<Bitmap> LJIIIIZZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Bitmap[]{BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de1), BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de2)});

    @Override // X.InterfaceC661320Pq3
    public final int LIZJ() {
        return 1;
    }

    @Override // X.InterfaceC661320Pq3
    public final int LJLLLL() {
        return 6;
    }

    @Override // X.InterfaceC661320Pq3
    public final boolean LJZI() {
        return false;
    }

    @Override // X.InterfaceC661320Pq3
    public final boolean LLF() {
        return true;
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
    public final int LL() {
        return C1621630sBy.LJ(R.color.__res_0x7f062039);
    }

    @Override // X.InterfaceC661320Pq3
    public final int LJLLJ() {
        if (KtvSettingHelper.LJIJJLI()) {
            return KtvSettingHelper.LJIIIZ();
        }
        return C668970Q5s.LJIL();
    }

    @Override // X.InterfaceC661320Pq3
    public final Pair<String, String> LJLLLLLL() {
        return TuplesKt.to("#FF4BE8", "#FF386B");
    }

    @Override // X.InterfaceC661320Pq3
    public final void clear() {
        ((LinkedHashMap) this.LIZJ).clear();
        this.LIZIZ.dispose();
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
    }

    @Override // X.InterfaceC661320Pq3
    public final List<Drawable> LJLLL(Integer num, boolean z) {
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                if (num.intValue() == 3) {
                    if (z) {
                        return this.LJ;
                    }
                    return this.LJFF;
                }
            } else {
                return this.LIZLLL;
            }
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC661320Pq3
    public final List<Bitmap> LJZ(Integer num, boolean z) {
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                if (num.intValue() == 3) {
                    if (z) {
                        return this.LJII;
                    }
                    return this.LJIIIIZZ;
                }
            } else {
                return this.LJI;
            }
        }
        return this.LJI;
    }

    public final void LIZIZ(IImageModel iImageModel, String str) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            if (iImageModel != null && !iImageModel.isValid()) {
                return;
            }
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS140S1100000_15(this, str, 7), 268), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(103), 268)), this.LIZIZ);
        }
    }

    @Override // X.InterfaceC661320Pq3
    public final List<Drawable> LJLZ(Integer num, boolean z) {
        if (num != null) {
            if (num.intValue() != 1) {
                if (num != null) {
                    if (num.intValue() != 2) {
                        if (num.intValue() == 3) {
                            if (z) {
                                return CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de0), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de1), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de2), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de3), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de4)});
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
        MidiSkinDressInfo midiSkinDressInfo;
        MidiSkinMaterial material2;
        FeedbackMaterial feedback2;
        IImageModel good;
        List<String> urls2;
        String str;
        MidiSkinDressInfo midiSkinDressInfo2;
        MidiSkinMaterial material3;
        FeedbackMaterial feedback3;
        IImageModel perfect;
        List<String> urls3;
        String str2;
        MidiSkinDressInfo midiSkinDressInfo3;
        MidiSkinMaterial material4;
        FeedbackMaterial feedback4;
        IImageModel advanPerfectTx;
        List<String> urls4;
        String str3;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                if (z) {
                    if (!LIZ() || (midiSkinDressInfo3 = this.LIZ) == null || (material4 = midiSkinDressInfo3.getMaterial()) == null || (feedback4 = material4.getFeedback()) == null || (advanPerfectTx = feedback4.getAdvanPerfectTx()) == null || (urls4 = advanPerfectTx.getUrls()) == null || (str3 = (String) CollectionsKt___CollectionsKt.first((List) urls4)) == null) {
                        String str4 = C661980Pr7.LIZ;
                        return C661980Pr7.LIZJ;
                    }
                    return str3;
                }
                if (LIZ() && (midiSkinDressInfo2 = this.LIZ) != null && (material3 = midiSkinDressInfo2.getMaterial()) != null && (feedback3 = material3.getFeedback()) != null && (perfect = feedback3.getPerfect()) != null && (urls3 = perfect.getUrls()) != null && (str2 = (String) CollectionsKt___CollectionsKt.first((List) urls3)) != null) {
                    return str2;
                }
                String str5 = C661980Pr7.LIZ;
                return C661980Pr7.LJI;
            }
            if (LIZ() && (midiSkinDressInfo = this.LIZ) != null && (material2 = midiSkinDressInfo.getMaterial()) != null && (feedback2 = material2.getFeedback()) != null && (good = feedback2.getGood()) != null && (urls2 = good.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.first((List) urls2)) != null) {
                return str;
            }
            String str6 = C661980Pr7.LIZ;
            return C661980Pr7.LJFF;
        }
        if (LIZ()) {
            MidiSkinDressInfo midiSkinDressInfo4 = this.LIZ;
            if (midiSkinDressInfo4 == null || (material = midiSkinDressInfo4.getMaterial()) == null || (feedback = material.getFeedback()) == null || (nice = feedback.getNice()) == null || (urls = nice.getUrls()) == null) {
                return null;
            }
            return (String) CollectionsKt___CollectionsKt.first((List) urls);
        }
        String str7 = C661980Pr7.LIZ;
        return C661980Pr7.LJ;
    }
}
