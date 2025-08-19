package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.lighten.core.Lighten;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasEnterEditNextImpl;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.flow.RefactorStage;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDslFunctionsKt;
import com.ss.android.ugc.aweme.services.composer.edit.ImageAlbumCompat;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Images;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.images.ImageAlbum;
import dmt.av.video.SingleImageCoverBitmapData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0RJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698150RJy extends RefactorStage {
    public static final C698150RJy LIZ = new C698150RJy();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(final C0RK1 pageAction) {
        VideoComposer oldEditor;
        EditComposerCompat editor;
        ImageAlbumCompat imageAlbumCompat;
        VideoComposer oldEditor2;
        List<AVChallenge> listDw;
        FaceStickerBean currentSticker;
        BeautyMetadata beautyMetadataInvoke;
        FilterBean filterBeanInvoke;
        InterfaceC700130RRo interfaceC700130RRoB;
        C0RVB c0rvbStickerChanges;
        MutableLiveData mutableLiveDataLJIIJJI;
        C0RW2 c0rw2;
        String strM0;
        FaceStickerBean currentSticker2;
        String strM02;
        Intrinsics.checkNotNullParameter(pageAction, "pageAction");
        List<String> draftImageList = null;
        InterfaceC690940Qwj interfaceC690940QwjInvoke = null;
        List<String> draftImageList2 = null;
        draftImageList = null;
        if (!(pageAction instanceof C0RK4)) {
            if (pageAction instanceof C698160RJz) {
                C698160RJz c698160RJz = (C698160RJz) pageAction;
                PhotoMvGoNextImpl photoMvGoNextImpl = new PhotoMvGoNextImpl(c698160RJz.LIZ, c698160RJz.LIZIZ, false, true, false, false, 112);
                ShortVideoContext shortVideoContext = c698160RJz.LJ;
                shortVideoContext.LJIILJJIL().setStartTime(Long.valueOf(System.currentTimeMillis()));
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c698160RJz.LIZLLL);
                PhotoMvGoNextImpl.PhotoMvGoNextListener photoMvGoNextListener = new PhotoMvGoNextImpl.PhotoMvGoNextListener() { // from class: X.0RK0
                    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
                    public final void onFinish() {
                        LIZ(-1, false);
                    }

                    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
                    public final void onFinish(int i) {
                        boolean z;
                        if (i != -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        LIZ(i, z);
                    }

                    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
                    public final void LIZ(int i, boolean z) {
                        ((C698160RJz) pageAction).LJIIIIZZ.invoke(Boolean.valueOf(z));
                        if (!z) {
                            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11853e, ((C698160RJz) pageAction).LIZ);
                        }
                    }
                };
                InterfaceC688630Qt0 interfaceC688630Qt0Invoke = c698160RJz.LJI.invoke();
                if (interfaceC688630Qt0Invoke != null && (currentSticker2 = interfaceC688630Qt0Invoke.getCurrentSticker()) != null) {
                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = c698160RJz.LJI.invoke();
                    if (interfaceC688630Qt0Invoke2 != null && (strM02 = interfaceC688630Qt0Invoke2.M0()) != null && strM02.length() > 0) {
                        currentSticker2.setMentionUserInfo(strM02);
                    }
                } else {
                    currentSticker2 = null;
                }
                photoMvGoNextImpl.LJ(shortVideoContext, listListOf, photoMvGoNextListener, false, currentSticker2, true, c698160RJz.LJIIIZ, c698160RJz.LJII, true, c698160RJz.LJIIJ, null, null);
                return;
            }
            if (!(pageAction instanceof C0RK5)) {
                if (pageAction instanceof C698140RJx) {
                    C698140RJx c698140RJx = (C698140RJx) pageAction;
                    LIZ.getClass();
                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke3 = c698140RJx.LJ.invoke();
                    if (interfaceC688630Qt0Invoke3 != null) {
                        listDw = interfaceC688630Qt0Invoke3.dw();
                    } else {
                        listDw = null;
                    }
                    FragmentActivity fragmentActivity = c698140RJx.LIZ;
                    LifecycleOwner lifecycleOwner = c698140RJx.LIZIZ;
                    ShortVideoContext shortVideoContext2 = c698140RJx.LIZJ;
                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke4 = c698140RJx.LJ.invoke();
                    if (interfaceC688630Qt0Invoke4 != null && (currentSticker = interfaceC688630Qt0Invoke4.getCurrentSticker()) != null) {
                        InterfaceC688630Qt0 interfaceC688630Qt0Invoke5 = c698140RJx.LJ.invoke();
                        if (interfaceC688630Qt0Invoke5 != null && (strM0 = interfaceC688630Qt0Invoke5.M0()) != null && strM0.length() > 0) {
                            currentSticker.setMentionUserInfo(strM0);
                        }
                    } else {
                        currentSticker = null;
                    }
                    Function0<BeautyMetadata> function0 = c698140RJx.LJI;
                    if (function0 != null) {
                        beautyMetadataInvoke = function0.invoke();
                    } else {
                        beautyMetadataInvoke = null;
                    }
                    Function0<FilterBean> function02 = c698140RJx.LJII;
                    if (function02 != null) {
                        filterBeanInvoke = function02.invoke();
                    } else {
                        filterBeanInvoke = null;
                    }
                    Function0<InterfaceC690940Qwj> function03 = c698140RJx.LJIIIIZZ;
                    if (function03 != null) {
                        interfaceC690940QwjInvoke = function03.invoke();
                    }
                    C0RX0 c0rx0 = new C0RX0(fragmentActivity, lifecycleOwner, shortVideoContext2, true, currentSticker, listDw, beautyMetadataInvoke, filterBeanInvoke, interfaceC690940QwjInvoke, c698140RJx.LJIIIZ, c698140RJx.LJIIJJI);
                    String str = C687760Qrb.LIZ;
                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke6 = c698140RJx.LJ.invoke();
                    if (interfaceC688630Qt0Invoke6 != null && (interfaceC700130RRoB = interfaceC688630Qt0Invoke6.B()) != null && (c0rvbStickerChanges = interfaceC700130RRoB.stickerChanges()) != null && (mutableLiveDataLJIIJJI = c0rvbStickerChanges.LJIIJJI()) != null && (c0rw2 = (C0RW2) mutableLiveDataLJIIJJI.getValue()) != null) {
                        c0rx0.LJIIZILJ = c0rw2.LIZJ;
                    }
                    C0RX1 c0rx1 = new C0RX1(c0rx0, c698140RJx.LIZLLL, null, false, null, 1, new ALambdaS900S0100000_16(c698140RJx, 363), new ALambdaS900S0100000_16(c698140RJx, 364), 84);
                    if (c698140RJx.LJFF.LIZLLL != null) {
                        C519800KJz.LIZ("cache bitmap after takeing photo", "success");
                        InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
                        if (interfaceC1214770hbkLIZ != null) {
                            C0R8G c0r8g = c698140RJx.LJFF;
                            interfaceC1214770hbkLIZ.LJ(c0r8g.LIZLLL, Uri.parse(c0r8g.LIZJ));
                        }
                        C519800KJz.LIZ("cache bitmap after takeing photo", "cache success");
                    } else {
                        C519800KJz.LIZ("cache bitmap after takeing photo", "cache failed");
                    }
                    C0R8G c0r8g2 = c698140RJx.LJFF;
                    String str2 = c0r8g2.LIZJ;
                    int i = c0r8g2.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C0R8G c0r8g3 = c698140RJx.LJFF;
                    new PhotoCanvasEnterEditNextImpl(c0rx1, new SingleImageCoverBitmapData(str2, i, -1, jCurrentTimeMillis, 1, c0r8g3.LIZ, c0r8g3.LIZIZ, c0r8g3.LIZJ, c0r8g3.LJII, null)).LJFF();
                    return;
                }
                if (!(pageAction instanceof C0RK3)) {
                    if (pageAction instanceof C0R9T) {
                        C0R9T c0r9t = (C0R9T) pageAction;
                        if (C701330RWe.LJJJJI(c0r9t.LIZLLL)) {
                            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS901S0100000_17(c0r9t, 112));
                            return;
                        }
                        Creation creation = c0r9t.LIZLLL.U6;
                        if (creation != null) {
                            oldEditor = creation.getOldEditor();
                        } else {
                            oldEditor = null;
                        }
                        if (oldEditor != null) {
                            Creation creation2 = c0r9t.LIZLLL.U6;
                            if (creation2 == null || (oldEditor2 = creation2.getOldEditor()) == null) {
                                return;
                            }
                            oldEditor2.setFrom(ComposerFrom.PHOTO_STAGE);
                            Images images = oldEditor2.getImages();
                            if (images != null) {
                                draftImageList2 = images.getDraftImageList();
                            }
                            oldEditor2.images(new ALambdaS485S0200000_12((List) draftImageList2, (List<String>) c0r9t, (C0R9T) 269));
                            Mob mob = oldEditor2.getMob();
                            if (mob != null) {
                                mob.setEnterFrom("comment_shoot_page");
                            }
                            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS485S0200000_12(c0r9t, oldEditor2, 270));
                            return;
                        }
                        Creation creation3 = c0r9t.LIZLLL.U6;
                        if (creation3 == null || (editor = creation3.getEditor()) == null) {
                            return;
                        }
                        editor.setFrom(ComposerFrom.PHOTO_STAGE_NEW);
                        ImageAlbum imageAlbum = editor.getImageAlbum();
                        if ((imageAlbum instanceof ImageAlbumCompat) && (imageAlbumCompat = (ImageAlbumCompat) imageAlbum) != null) {
                            draftImageList = imageAlbumCompat.getDraftImageList();
                        }
                        editor.setImageAlbum(EditComposerDslFunctionsKt.images(new ALambdaS485S0200000_12((List) draftImageList, (List<String>) c0r9t, (C0R9T) 271)));
                        Creation creation4 = c0r9t.LIZLLL.U6;
                        Intrinsics.checkNotNull(creation4);
                        BizData bizData = creation4.getBizData();
                        if (bizData == null) {
                            bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                        }
                        bizData.setEnterFrom("comment_shoot_page");
                        creation4.setBizData(bizData);
                        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS235S0300000_12(c0r9t, editor, creation4, 66));
                        return;
                    }
                    if (pageAction instanceof C694940R7p) {
                        C2268221DjV.LIZ().LJL().LJIIIZ(((C694940R7p) pageAction).LIZ);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                int i2 = C527120Kf5.LIZ;
                throw null;
            }
            LIZ.getClass();
            throw null;
        }
        new PhotoMvGoNextImpl(null, null, true, true, false, false, 112);
        throw null;
    }
}
