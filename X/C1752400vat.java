package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0vat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752400vat {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String LJFF(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length != 0) {
                StringBuilder sb = new StringBuilder(bArr.length * 2);
                for (byte b : bArr) {
                    char[] cArr = LIZ;
                    sb.append(cArr[(b >>> 4) & 15]);
                    sb.append(cArr[b & 15]);
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            return "";
        }
        return "";
    }

    public static void LIZIZ(BaseContent baseContent) {
        String inlineSign;
        StoryPictureContent storyPictureContent;
        String inlinePic;
        String inlineSign2;
        if ((baseContent instanceof StoryPictureContent) && ((inlinePic = (storyPictureContent = (StoryPictureContent) baseContent).getInlinePic()) == null || inlinePic.length() == 0 || (inlineSign2 = storyPictureContent.getInlineSign()) == null || inlineSign2.length() == 0)) {
            storyPictureContent.setInlinePic(null);
            storyPictureContent.setInlineSign(null);
        }
        if (baseContent instanceof StoryVideoContent) {
            StoryVideoContent storyVideoContent = (StoryVideoContent) baseContent;
            String inlinePic2 = storyVideoContent.getInlinePic();
            if (inlinePic2 == null || inlinePic2.length() == 0 || (inlineSign = storyVideoContent.getInlineSign()) == null || inlineSign.length() == 0) {
                storyVideoContent.setInlinePic(null);
                storyVideoContent.setInlineSign(null);
            }
        }
    }

    public static boolean LJII(FrescoLoadParams param) {
        ResizeOptions resizeOptions;
        String str;
        ImageRequest imageRequestBuild;
        List<String> urlList;
        List<String> urlList2;
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        int i2 = param.LJFF;
        String str2 = null;
        if (i2 > 0 && (i = param.LJI) > 0) {
            float f = param.LJII;
            if (f > 0.0f) {
                resizeOptions = new ResizeOptions(i2, i, f);
            } else {
                resizeOptions = new ResizeOptions(i2, i);
            }
        } else {
            resizeOptions = null;
        }
        ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
        UrlModel urlModel = param.LIZJ;
        if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
        } else {
            str = null;
        }
        ImageRequestBuilder imageRequestBuilderLJJIFFI = ImFrescoHelper.LJJIFFI(imFrescoHelper, str, param.LJIIIIZZ, param.LJIIJ, resizeOptions, param.LJIIIZ, param.LJIJ, param.LJIJI, param.LJIJJ, param.LJJII, param.LJIILIIL, null, 1024);
        if (imageRequestBuilderLJJIFFI != null) {
            imageRequestBuild = imageRequestBuilderLJJIFFI.build();
        } else {
            imageRequestBuild = null;
        }
        CacheKey bitmapCacheKey = Fresco.getImagePipeline().getCacheKeyFactory().getBitmapCacheKey(imageRequestBuild, null);
        boolean zIsInBitmapMemoryCache = Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequestBuild);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inline/vh inCache = ");
        sb.append(zIsInBitmapMemoryCache);
        sb.append(", param.width = ");
        sb.append(param.LJFF);
        sb.append(", param.height = ");
        sb.append(param.LJI);
        sb.append(", key = ");
        sb.append(bitmapCacheKey.hashCode());
        sb.append(" param.url = ");
        UrlModel urlModel2 = param.LIZJ;
        if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        sb.append(str2);
        IMLog.i(StringBuilderCache.release(sb));
        return zIsInBitmapMemoryCache;
    }

    public static String LJI(String key, String data) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = key.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
            byte[] bytes2 = data.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return LJFF(mac.doFinal(bytes2));
        } catch (InvalidKeyException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.inl2", "gesig2whmac1", "java/security/InvalidKeyException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (NoSuchAlgorithmException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.mediaselectpage.sender.inl2", "gesig2whmac1", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    @JvmStatic
    public static final boolean LIZ(String str, BaseContent baseContent, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inline/enable from = ");
        sb.append(from);
        IMLog.i(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (conversationLJII == null) {
                IMLog.i("inline/enable return false because: conversation == null");
                return false;
            }
            if (ConversationExtKt.LLF(conversationLJII)) {
                IMLog.i("inline/enable return false because: is fans group");
                return false;
            }
            if (baseContent instanceof StoryPictureContent) {
                boolean zCanGenerateInline = ((StoryPictureContent) baseContent).canGenerateInline();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inline/enable photo return ");
                sb2.append(zCanGenerateInline);
                IMLog.i(StringBuilderCache.release(sb2));
                return zCanGenerateInline;
            }
            if (baseContent instanceof StoryVideoContent) {
                boolean zCanGenerateInline2 = ((StoryVideoContent) baseContent).canGenerateInline();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("inline/enable video return ");
                sb3.append(zCanGenerateInline2);
                IMLog.i(StringBuilderCache.release(sb3));
                return zCanGenerateInline2;
            }
            IMLog.i("inline/enable should not reach here");
            return false;
        }
        IMLog.i("inline/enable return false because: conversationId == null");
        return false;
    }

    @JvmStatic
    public static final void LIZLLL(BaseContent content, UrlModel urlModel, String inlineString) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(inlineString, "inlineString");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inline/fill photo inline size = ");
        sb.append(inlineString.length());
        IMLog.i(StringBuilderCache.release(sb));
        if (inlineString.length() == 0) {
            IMLog.i("inline/fill inline error");
            LIZIZ(content);
            return;
        }
        if (!(urlModel instanceof EncryptUrlModel)) {
            IMLog.i("inline/fill urlModel type error");
            LIZIZ(content);
            return;
        }
        EncryptUrlModel encryptUrlModel = (EncryptUrlModel) urlModel;
        String skey = encryptUrlModel.getSkey();
        if (skey == null) {
            IMLog.i("inline/fill urlModel skey null");
            LIZIZ(content);
            return;
        }
        String oid = encryptUrlModel.getOid();
        if (oid == null) {
            IMLog.i("inline/fill urlModel oid null");
            LIZIZ(content);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(oid);
        sb2.append('\n');
        sb2.append(inlineString);
        String strLJI = LJI(skey, StringBuilderCache.release(sb2));
        if (strLJI == null) {
            IMLog.i("inline/fill sign null");
            LIZIZ(content);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("inline/fill photo sign size = ");
        sb3.append(strLJI.length());
        IMLog.i(StringBuilderCache.release(sb3));
        if (content instanceof StoryPictureContent) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) content;
            storyPictureContent.setInlinePic(inlineString);
            storyPictureContent.setInlineSign(strLJI);
            IMLog.i("inline/fill real set inline for photo");
        }
    }

    @JvmStatic
    public static final void LJ(BaseContent content, EncryptedVideoContent encryptedVideoContent, String inlineString) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(inlineString, "inlineString");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inline/fill video inline size = ");
        sb.append(inlineString.length());
        IMLog.i(StringBuilderCache.release(sb));
        if (inlineString.length() == 0) {
            IMLog.i("inline/fill inline error");
            LIZIZ(content);
            return;
        }
        if (encryptedVideoContent == null) {
            IMLog.i("inline/fill video content error");
            LIZIZ(content);
            return;
        }
        String secretKey = encryptedVideoContent.getSecretKey();
        if (secretKey == null) {
            IMLog.i("inline/fill urlModel skey null");
            LIZIZ(content);
            return;
        }
        String tosKey = encryptedVideoContent.getTosKey();
        if (tosKey == null) {
            IMLog.i("inline/fill urlModel oid null");
            LIZIZ(content);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(tosKey);
        sb2.append('\n');
        sb2.append(inlineString);
        String strLJI = LJI(secretKey, StringBuilderCache.release(sb2));
        if (strLJI == null) {
            IMLog.i("inline/fill sign null");
            LIZIZ(content);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("inline/fill video sign size = ");
        sb3.append(strLJI.length());
        IMLog.i(StringBuilderCache.release(sb3));
        if (content instanceof StoryVideoContent) {
            StoryVideoContent storyVideoContent = (StoryVideoContent) content;
            storyVideoContent.setInlinePic(inlineString);
            storyVideoContent.setInlineSign(strLJI);
            IMLog.i("inline/fill real set inline for video");
        }
    }

    public static void LJIIIIZZ(SimpleDraweeView simpleDraweeView, String str, String from, C0MZH c0mzh) {
        int length;
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                if (bArrDecode != null) {
                    length = bArrDecode.length;
                } else {
                    length = 0;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, length);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inline/decode use time = ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(", from = ");
                    sb.append(from);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (simpleDraweeView != null) {
                        if (c0mzh != null) {
                            GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                            if (hierarchy != null) {
                                hierarchy.setPlaceholderImageFocusPoint(c0mzh.LJ);
                            }
                            GenericDraweeHierarchy hierarchy2 = simpleDraweeView.getHierarchy();
                            if (hierarchy2 != null) {
                                hierarchy2.setPlaceholderImage(new BitmapDrawable(simpleDraweeView.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray), c0mzh.LIZLLL);
                            }
                        } else {
                            GenericDraweeHierarchy hierarchy3 = simpleDraweeView.getHierarchy();
                            if (hierarchy3 != null) {
                                hierarchy3.setPlaceholderImage(new BitmapDrawable(simpleDraweeView.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray), ScalingUtils.ScaleType.CENTER_CROP);
                            }
                        }
                        GenericDraweeHierarchy hierarchy4 = simpleDraweeView.getHierarchy();
                        if (hierarchy4 != null) {
                            hierarchy4.setFadeDuration(0);
                        }
                        simpleDraweeView.setTag("");
                        simpleDraweeView.setVisibility(0);
                        return;
                    }
                    return;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inline/decode return null, from = ");
            sb2.append(from);
            IMLog.i(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.inl2", "sinlpic1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("inline/decode exception = ");
            sb3.append(e);
            IMLog.i(StringBuilderCache.release(sb3));
        }
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, IInlineManager inlineManager, final String from, final BaseContent baseContent, boolean z, final Function2<? super BaseContent, ? super String, Unit> fillContent, final Function0<Unit> callback) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(inlineManager, "inlineManager");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(fillContent, "fillContent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inline/utils fillInlineContentThenDoNext path = ");
        sb.append(str);
        sb.append(", inlineManager = ");
        sb.append(inlineManager);
        sb.append(", from = ");
        sb.append(from);
        sb.append(", content = ");
        sb.append(baseContent);
        sb.append(", ensureInline = ");
        sb.append(z);
        sb.append(", ");
        IMLog.i(StringBuilderCache.release(sb));
        if (LIZ(str2, baseContent, from)) {
            if (str == null) {
                IMLog.i("inline/utils fillInlineContentThenDoNext path null");
                callback.invoke();
                return;
            }
            if (z) {
                inlineManager.LIZIZ(str, from, new InterfaceC2385471IJq() { // from class: X.0vPt
                    @Override // X.InterfaceC2385471IJq
                    public final void onFailed() {
                        IMLog.i("inline/utils fillInlineContentThenDoNext onFailed");
                        callback.invoke();
                    }

                    @Override // X.InterfaceC2385471IJq
                    public final void onSuccess(String resources) {
                        Intrinsics.checkNotNullParameter(resources, "resources");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("inline/utils fillInlineContentThenDoNext onSuccess for ");
                        sb2.append(from);
                        IMLog.i(StringBuilderCache.release(sb2));
                        BaseContent baseContent2 = baseContent;
                        if (baseContent2 != null) {
                            fillContent.invoke(baseContent2, resources);
                        }
                        callback.invoke();
                    }
                });
                return;
            }
            String strLIZ = inlineManager.LIZ(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inline/utils fillInlineContentThenDoNext not ensure inlineStr = ");
            if (strLIZ != null) {
                numValueOf = Integer.valueOf(strLIZ.length());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            sb2.append(", from = ");
            sb2.append(from);
            IMLog.i(StringBuilderCache.release(sb2));
            if (strLIZ != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
                IMLog.i("inline/utils fillInlineContentThenDoNext not ensure, but has inline");
                if (baseContent != null) {
                    fillContent.invoke(baseContent, strLIZ);
                }
            }
            callback.invoke();
            return;
        }
        IMLog.i("inline/utils fillInlineContentThenDoNext callSuper");
        callback.invoke();
    }
}
