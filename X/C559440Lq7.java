package X;

import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.image.BaseImageManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherImgInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Lq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559440Lq7 implements InterfaceC559400Lq3 {
    public final View LIZ;
    public final IMDetailFeedContextImpl LIZIZ;
    public PopupToast LIZJ;
    public C557350Lmk LIZLLL;

    public final void LIZ() {
        PopupToast popupToast = this.LIZJ;
        if (popupToast != null) {
            try {
                if (popupToast.LIZLLL.isShowing()) {
                    popupToast.LIZLLL.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.f.com3.AwemePublishComponent", "disloa", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        String string;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.u6__res_0x7f0a8abe);
        if (textView != null) {
            Message messageLJIIL = this.LIZIZ.LJIIL();
            if (messageLJIIL != null && (messageLJIIL.getMsgType() == 141 || messageLJIIL.getMsgType() == 153)) {
                Context context = textView.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f114b8c);
                } else {
                    string = null;
                }
                textView.setText(string);
                C557350Lmk c557350Lmk = this.LIZLLL;
                if (c557350Lmk != null) {
                    c557350Lmk.LIZIZ();
                }
            } else {
                PlatformAbility.LIZIZ.getBrand().getString(R.string.__res_0x7f1146b2, (Map<String, String>) null);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS50S0100000_13(this, 173));
        Message messageLJIIL2 = this.LIZIZ.LJIIL();
        if (messageLJIIL2 != null && messageLJIIL2.getMsgType() == 141) {
            return;
        }
        Message messageLJIIL3 = this.LIZIZ.LJIIL();
        if (messageLJIIL3 != null && messageLJIIL3.getMsgType() == 153) {
            return;
        }
        C557350Lmk c557350Lmk2 = new C557350Lmk();
        this.LIZLLL = c557350Lmk2;
        c557350Lmk2.LIZJ();
    }

    public final void LIZLLL(Message message) {
        List<ShootTogetherImgInfo> mixedImages;
        PopupToast popupToast = this.LIZJ;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        final ShootTogetherContent shootTogetherContent = null;
        this.LIZJ = DuxToast.showDoubleBallLoadingToast(this.LIZIZ.LJIIIZ(), null);
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        if (baseContentLJLIL instanceof ShootTogetherContent) {
            shootTogetherContent = (ShootTogetherContent) baseContentLJLIL;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (shootTogetherContent != null && (mixedImages = shootTogetherContent.getMixedImages()) != null) {
            Iterator<T> it = mixedImages.iterator();
            while (it.hasNext()) {
                C2226908hE c2226908hELIZ = C2227308hI.LIZ(EncryptUrlModel.convert(((ShootTogetherImgInfo) it.next()).getUrl()));
                linkedHashMap.put(c2226908hELIZ.LIZIZ.get(0), c2226908hELIZ);
            }
        }
        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        final int size = linkedHashMap.size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherPhotoSize: ");
        sb.append(size);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        final ArrayList arrayList = new ArrayList();
        for (final Map.Entry entry : linkedHashMap.entrySet()) {
            final boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
            final boolean zUserFrescoImEncryptCache = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();
            String strLJIL = ImFrescoHelper.LJIL(applicationContext, (String) entry.getKey(), zUserFrescoImPrivateCache, zUserFrescoImEncryptCache);
            if ((!StringsKt__StringsKt.isBlank(strLJIL)) && C1900090zR6.LIZ(strLJIL)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ShootTogetherPhotoLocalPath: ");
                sb2.append(strLJIL);
                sb2.append(" : ");
                sb2.append((String) entry.getKey());
                ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb2));
                LIZIZ(size, strLJIL, arrayList, shootTogetherContent);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ShootTogetherPhotoRemoteUrl: ");
                sb3.append((String) entry.getKey());
                ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb3));
                LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(entry.getValue());
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(applicationContext);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load, "shoot_together");
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJIJ = CacheChoice.CUSTOM;
                if (zUserFrescoImPrivateCache) {
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJJJI = "im_private_fresco_cache";
                } else if (zUserFrescoImEncryptCache) {
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJJJI = "im_encrypt_fresco_cache";
                } else {
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJIJ = CacheChoice.DEFAULT;
                }
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new DummyImageLoadListener() { // from class: X.0Lq9
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message2;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ShootTogetherOnFailed: ");
                        sb4.append(arrayList.size());
                        sb4.append(" : ");
                        if (th != null) {
                            message2 = th.getMessage();
                        } else {
                            message2 = null;
                        }
                        sb4.append(message2);
                        ShootTogetherHelper.LJIILL(StringBuilderCache.release(sb4));
                        this.LIZ();
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        boolean z;
                        String strLJIL2 = ImFrescoHelper.LJIL(applicationContext, entry.getKey(), zUserFrescoImPrivateCache, zUserFrescoImEncryptCache);
                        if (strLJIL2.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z && C1900090zR6.LIZ(strLJIL2)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("ShootTogetherOnCompleted 1: ");
                            sb4.append(arrayList.size());
                            sb4.append(" : ");
                            sb4.append(strLJIL2);
                            ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb4));
                            this.LIZIZ(size, strLJIL2, arrayList, shootTogetherContent);
                            return;
                        }
                        if (bitmap != null && !bitmap.isRecycled()) {
                            String path = new File(new BaseImageManager(applicationContext).getTmpDir(), String.valueOf(System.currentTimeMillis())).getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("ShootTogetherOnCompleted 2: ");
                            sb5.append(arrayList.size());
                            sb5.append(" : ");
                            sb5.append(path);
                            ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb5));
                            C1745420vPd.LIZJ(100, path, bitmap);
                            this.LIZIZ(size, path, arrayList, shootTogetherContent);
                            return;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("ShootTogetherOnCompleted error: ");
                        sb6.append(arrayList.size());
                        sb6.append(" : ");
                        sb6.append(entry.getKey());
                        ShootTogetherHelper.LJIILL(StringBuilderCache.release(sb6));
                        this.LIZ();
                    }
                });
            }
        }
    }

    public C559440Lq7(View rootLayout, IMDetailFeedContextImpl imContext) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZ = rootLayout;
        this.LIZIZ = imContext;
    }

    public final void LIZIZ(int i, String str, List<String> list, ShootTogetherContent shootTogetherContent) {
        list.add(str);
        if (list.size() == i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startShootTogetherPost: ");
            sb.append(list.size());
            ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
            LIZ();
            Activity activityLIZ = ContextExtKt.LIZ(this.LIZIZ.LJIIIZ());
            Intrinsics.checkNotNull(activityLIZ);
            C0MG8.LIZ(activityLIZ, list, shootTogetherContent);
        }
    }
}
