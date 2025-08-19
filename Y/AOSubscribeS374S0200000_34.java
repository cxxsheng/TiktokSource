package Y;

import X.C1724620us5;
import X.C1748520vUd;
import X.C1754270vdu;
import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC1736910vBu;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelDataManager;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.PlayPanelMatchParam;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.experiment.ImageShareCallbackFixExperiment;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic.ABIMSharePicNewInstanceFix;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AOSubscribeS374S0200000_34 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Pair<String, Bitmap>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS374S0200000_34 aOSubscribeS374S0200000_34, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Context context = (Context) aOSubscribeS374S0200000_34.l0;
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(((PlayPanelMatchParam) aOSubscribeS374S0200000_34.l1).getResource()));
        final PlayPanelMatchParam playPanelMatchParam = (PlayPanelMatchParam) aOSubscribeS374S0200000_34.l1;
        ImFrescoHelper.LJJIIZI(context, urlModel, new ImageLoadListener() { // from class: X.0v0n
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                if (!emitter.isDisposed()) {
                    emitter.onError(new Throwable("load remote url fails"));
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (!emitter.isDisposed()) {
                    if (bitmap == null) {
                        emitter.onError(new Throwable("load remote url fails"));
                        return;
                    }
                    ObservableEmitter<Pair<String, Bitmap>> observableEmitter = emitter;
                    String key = playPanelMatchParam.getKey();
                    String str = "";
                    if (key == null) {
                        key = "";
                    }
                    observableEmitter.onNext(new Pair<>(key, bitmap));
                    LruCache<String, Bitmap> lruCache = FeaturePanelDataManager.LIZLLL;
                    String resource = playPanelMatchParam.getResource();
                    if (resource != null) {
                        str = resource;
                    }
                    lruCache.put(str, bitmap);
                    emitter.onComplete();
                }
            }
        }, -1, -1, "ImFrescoHelper.loadBitmapLighten");
    }

    public static final void subscribe$1(AOSubscribeS374S0200000_34 aOSubscribeS374S0200000_34, final ObservableEmitter it) {
        StoryPictureContent storyPictureContent;
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> listLJ = C1748520vUd.LJ(((C1847130y3g) aOSubscribeS374S0200000_34.l0).LJ);
        C1724620us5 c1724620us5 = ((C1847130y3g) aOSubscribeS374S0200000_34.l0).LIZ;
        if (((Boolean) ABIMSharePicNewInstanceFix.LIZ.getValue()).booleanValue()) {
            BaseContent baseContentCopyWithoutRef = ((C579520MhP) aOSubscribeS374S0200000_34.l1).LIZ.copyWithoutRef();
            if (baseContentCopyWithoutRef instanceof StoryPictureContent) {
                storyPictureContent = (StoryPictureContent) baseContentCopyWithoutRef;
            } else {
                storyPictureContent = null;
            }
        } else {
            storyPictureContent = (StoryPictureContent) ((C579520MhP) aOSubscribeS374S0200000_34.l1).LIZ;
        }
        Iterator it2 = ((ArrayList) listLJ).iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Map<String, String> map = c1724620us5.LJIJI;
            String str3 = "";
            if (map == null || (str = map.get("message_click_btn")) == null) {
                str = "";
            }
            HashMap<String, String> map2 = new HashMap<>();
            String str4 = c1724620us5.LIZ;
            if (str4 == null) {
                str4 = "";
            }
            map2.put("message_enter_from", str4);
            String str5 = c1724620us5.LIZIZ;
            if (str5 != null) {
                str3 = str5;
            }
            map2.put("message_enter_method", str3);
            map2.put("message_click_btn", str);
            final C1847130y3g c1847130y3g = (C1847130y3g) aOSubscribeS374S0200000_34.l0;
            SharePackage sharePackage = c1847130y3g.LIZJ;
            final C579520MhP c579520MhP = (C579520MhP) aOSubscribeS374S0200000_34.l1;
            iChatRoomServiceLIZIZ.LJJLIIJ(str2, storyPictureContent, c1724620us5, map2, sharePackage, new InterfaceC1736910vBu() { // from class: X.0vMp
                @Override // X.InterfaceC1736910vBu
                public final void onMsgSend() {
                    it.onNext(c579520MhP);
                    if (((Boolean) ImageShareCallbackFixExperiment.LIZ.getValue()).booleanValue()) {
                        C1847130y3g c1847130y3g2 = c1847130y3g;
                        Iterator<T> it3 = c1847130y3g2.LJFF.iterator();
                        while (it3.hasNext()) {
                            ((IImShareCallback) it3.next()).onShareSuccessWithUser(c1847130y3g2.LIZJ, c1847130y3g2.LJ);
                        }
                    }
                }
            });
        }
    }

    public AOSubscribeS374S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
