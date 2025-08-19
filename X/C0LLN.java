package X;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.util.BooleanAsIntTypeAdapter;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LLN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        File file = new File(str);
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    FilesKt__UtilsKt.deleteRecursively(file);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.sti25", "chfi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        FileUtils.LJII(str, true);
    }

    public static Pair LJ(int i, int i2) {
        C2268221DjV.LIZ().getApplicationService().getClass();
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        int iLIZJ = C706770RhA.LIZJ(application);
        int iLJIIIZ = C706770RhA.LJIIIZ(application);
        if (iLIZJ * 9 > iLJIIIZ * 16) {
            iLIZJ = AVScreenAdaptPresenter.LIZ.LIZ();
        }
        if (C542540L9l.LIZIZ(i, i2)) {
            return new Pair(Integer.valueOf((i * iLIZJ) / i2), Integer.valueOf(iLIZJ));
        }
        return new Pair(Integer.valueOf(iLJIIIZ), Integer.valueOf((i2 * iLJIIIZ) / i));
    }

    public static Pair LJI(int i, int i2) {
        C2268221DjV.LIZ().getApplicationService().getClass();
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        int iLIZJ = C706770RhA.LIZJ(application);
        int iLJIIIZ = C706770RhA.LJIIIZ(application);
        if (application.getResources().getConfiguration().orientation == 2) {
            iLJIIIZ = iLIZJ;
            iLIZJ = iLJIIIZ;
        }
        if (iLIZJ * 9 > iLJIIIZ * 16) {
            iLIZJ = AVScreenAdaptPresenter.LIZ.LIZ();
        }
        if (C542540L9l.LIZIZ(i, i2)) {
            return new Pair(Integer.valueOf((i * iLIZJ) / i2), Integer.valueOf(iLIZJ));
        }
        return new Pair(Integer.valueOf(iLJIIIZ), Integer.valueOf((i2 * iLJIIIZ) / i));
    }

    public static void LJFF(Context context, final String effectId, final Function1 onGetSuccess, final Function1 onGetError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(onGetSuccess, "onGetSuccess");
        Intrinsics.checkNotNullParameter(onGetError, "onGetError");
        final C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(context, true, null);
        c0gu1LIZIZ.LJJLIIIJ("dy_edit_video_sticker", new IFetchEffectChannelListener() { // from class: X.0G0r
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                C0GU1 c0gu1 = c0gu1LIZIZ;
                String str = effectId;
                final Function1<Effect, Unit> function1 = onGetSuccess;
                final Function1<Throwable, Unit> function12 = onGetError;
                c0gu1.LJIIJJI(str, null, new IFetchEffectListener() { // from class: X.0G0p
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        if (effect != null) {
                            function1.invoke(effect);
                        }
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        function12.invoke(e.getException());
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                    String str = effectId;
                    Iterator<T> it = allCategoryEffects.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((Effect) next).getEffectId(), str)) {
                            if (next != null) {
                                onGetSuccess.invoke(next);
                                return;
                            }
                        }
                    }
                }
                C0GU1 c0gu1 = c0gu1LIZIZ;
                String str2 = effectId;
                final Function1<Effect, Unit> function1 = onGetSuccess;
                final Function1<Throwable, Unit> function12 = onGetError;
                c0gu1.LJIIJJI(str2, null, new IFetchEffectListener() { // from class: X.0G0q
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        if (effect != null) {
                            function1.invoke(effect);
                        }
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        function12.invoke(e.getException());
                    }
                });
            }
        });
    }

    public static Triple LJII(Context context, View view, float f, float f2, Pair avScreenSize) {
        float maxTextLength;
        float textNumbers;
        int measuredWidth;
        int measuredHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(avScreenSize, "avScreenSize");
        FrameLayout frameLayout = new FrameLayout(context);
        int iIntValue = ((Number) avScreenSize.getFirst()).intValue();
        int iIntValue2 = ((Number) avScreenSize.getSecond()).intValue();
        frameLayout.layout(0, 0, iIntValue, iIntValue2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iIntValue2, 1073741824);
        frameLayout.addView(view);
        frameLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        frameLayout.layout(0, 0, iIntValue, iIntValue2);
        if (view instanceof C742900SyL) {
            C742890SyK c742890SyK = (C742890SyK) view;
            BaseSocialStickerInputView mBaseView = c742890SyK.getMBaseView();
            if (mBaseView != null) {
                measuredWidth = mBaseView.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            BaseSocialStickerInputView mBaseView2 = c742890SyK.getMBaseView();
            if (mBaseView2 != null) {
                measuredHeight = mBaseView2.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_layout);
            float f3 = iIntValue;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setX((f3 * f) - (measuredWidth / 2));
            float f4 = iIntValue2;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setY((f4 * f2) - (measuredHeight / 2));
            maxTextLength = measuredWidth / f3;
            textNumbers = measuredHeight / f4;
        } else if (view instanceof C734260SkP) {
            C734260SkP c734260SkP = (C734260SkP) view;
            maxTextLength = (c734260SkP.getMaxTextLength() * UIUtils.dip2Px(C765500Tth.LIZIZ(), c734260SkP.getTextSize())) / ((Number) avScreenSize.getFirst()).floatValue();
            textNumbers = (c734260SkP.getTextNumbers() * UIUtils.dip2Px(C765500Tth.LIZIZ(), c734260SkP.getTextSize())) / ((Number) avScreenSize.getSecond()).floatValue();
        } else {
            maxTextLength = 0.0f;
            textNumbers = 0.0f;
        }
        if (view instanceof C744010T0i) {
            C744010T0i c744010T0i = (C744010T0i) view;
            c744010T0i.setCenterX(f * iIntValue);
            c744010T0i.setCenterY(f2 * iIntValue2);
            view.invalidate();
        }
        frameLayout.layout(0, 0, frameLayout.getWidth(), frameLayout.getHeight());
        int videoWidth = C2268221DjV.LIZ().LJJJ().getVideoWidth();
        int videoHeight = C2268221DjV.LIZ().LJJJ().getVideoHeight();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(videoWidth, videoHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        float f5 = videoWidth;
        float f6 = videoHeight;
        if (f5 / f6 > frameLayout.getWidth() / frameLayout.getHeight()) {
            canvas.scale(f6 / frameLayout.getHeight(), f6 / frameLayout.getHeight());
            frameLayout.draw(canvas);
        } else {
            canvas.scale(f5 / frameLayout.getWidth(), f5 / frameLayout.getWidth());
            frameLayout.draw(canvas);
        }
        return new Triple(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Float.valueOf(maxTextLength), Float.valueOf(textNumbers));
    }

    public static String LIZ(int i, String hashTag, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(hashTag, "hashTag");
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        LinkedList linkedList = new LinkedList();
        NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
        normalTrackTimeStamp.setWidth(f3);
        normalTrackTimeStamp.setHeight(f4);
        normalTrackTimeStamp.setX(f);
        normalTrackTimeStamp.setY(f2);
        normalTrackTimeStamp.setScale(Float.valueOf(1.0f));
        linkedList.add(normalTrackTimeStamp);
        try {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.enableComplexMapKeySerialization();
            gsonBuilder.registerTypeAdapter(Integer.TYPE, new BooleanAsIntTypeAdapter());
            interactStickerStruct.setTrackList(GsonProtectorUtils.toJson(gsonBuilder.create(), linkedList));
        } catch (JsonIOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.sti25", "buildMainBusinessData", "com/google/gson/JsonIOException", ProfileManager.VERSION);
        }
        interactStickerStruct.setType(9);
        HashtagStruct hashtagStruct = new HashtagStruct();
        hashtagStruct.setHashtagName(hashTag);
        interactStickerStruct.setHashtagInfo(hashtagStruct);
        HashMap map = new HashMap();
        map.put("hashtag_sticker_id", "1230236");
        interactStickerStruct.setAttr(GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), map));
        interactStickerStruct.setIndex(i);
        ArrayList arrayList = new ArrayList();
        TextInteractionStickerStruct textInteractionStickerStruct = new TextInteractionStickerStruct();
        textInteractionStickerStruct.type = 2;
        HashtagStruct hashtagStruct2 = new HashtagStruct();
        hashtagStruct2.setHashtagName(hashTag);
        textInteractionStickerStruct.hashtagInfo = hashtagStruct2;
        arrayList.add(textInteractionStickerStruct);
        interactStickerStruct.setTextInteraction(arrayList);
        String strLIZ = C0TMS.LIZ("", CollectionsKt__CollectionsKt.mutableListOf(interactStickerStruct), InteractTrackPage.TRACK_PAGE_EDIT);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "addTracks(...)");
        return strLIZ;
    }

    public static StickerItemModel LIZJ(String imagePath, float f, float f2, int i, int i2, int i3, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        StickerItemModel stickerItemModel = new StickerItemModel("476219", imagePath, "", i, false, i2, i3, 11);
        stickerItemModel.currentOffsetX = f3;
        stickerItemModel.currentOffsetY = f4;
        stickerItemModel.w = f;
        stickerItemModel.h = f2;
        stickerItemModel.rotateAngle = f5;
        stickerItemModel.uiEndTime = i3;
        return stickerItemModel;
    }

    public static StickerItemModel LIZLLL(Effect effect, float f, float f2, int i, int i2, float f3, float f4, float f5, float f6, boolean z, int i3) {
        boolean z2;
        float f7;
        boolean z3 = z;
        float f8 = f5;
        float f9 = f4;
        float f10 = f6;
        float f11 = f3;
        int i4 = i2;
        if ((i3 & 2) != 0) {
            f = -1.0f;
        }
        if ((i3 & 4) != 0) {
            f2 = -1.0f;
        }
        if ((i3 & 32) != 0) {
            i4 = 0;
        }
        if ((i3 & 64) != 0) {
            f11 = 0.5f;
        }
        if ((i3 & 128) != 0) {
            f9 = 0.5f;
        }
        if ((i3 & 256) != 0) {
            f8 = 0.0f;
        }
        if ((i3 & 512) != 0) {
            f10 = 1.0f;
        }
        if ((i3 & 1024) != 0) {
            z3 = true;
        }
        Intrinsics.checkNotNullParameter(effect, "effect");
        StickerItemModel stickerItemModel = new StickerItemModel(effect.getEffect_id(), effect.getUnzipPath(), effect.getExtra(), i, false, 0, i4, 0);
        stickerItemModel.currentOffsetX = f11;
        stickerItemModel.currentOffsetY = f9;
        float f12 = -1.0f;
        if (f == -1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            f7 = -1.0f;
        } else {
            f7 = 2 * f;
        }
        stickerItemModel.normalizedWidth = f7;
        if (f2 != -1.0f) {
            f12 = 2 * f2;
        }
        stickerItemModel.normalizedHeight = f12;
        stickerItemModel.rotateAngle = f8;
        stickerItemModel.uiEndTime = i4;
        stickerItemModel.scale = f10;
        stickerItemModel.deletable = z3;
        return stickerItemModel;
    }
}
