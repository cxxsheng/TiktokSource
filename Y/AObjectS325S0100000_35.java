package Y;

import X.C15W6;
import X.C15WD;
import X.C1777080wEh;
import X.InterfaceC1765970vwm;
import X.InterfaceC1792860we9;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.bytedance.android.shopping.deepfeed.weights.video.VideoCoverLayout;
import com.bytedance.android.shopping.infeed.data.idl.HeaderBannerItemType;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class AObjectS325S0100000_35 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS325S0100000_35 aObjectS325S0100000_35, Object obj) {
        return TENativeLibsLoader.lambda$loadLibrary$0((InterfaceC1765970vwm) aObjectS325S0100000_35.l0, (List) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS325S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$2(AObjectS325S0100000_35 aObjectS325S0100000_35, Object obj) {
        VolumeTapsView volumeTapsView = (VolumeTapsView) aObjectS325S0100000_35.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        volumeTapsView.getClass();
        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, "VolumeTapsView");
        eventMapBuilder.appendParam("status", !volumeTapsView.A ? 1 : 0);
        return null;
    }

    public static final Object invoke$3(AObjectS325S0100000_35 aObjectS325S0100000_35, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            C1777080wEh c1777080wEh = (C1777080wEh) aObjectS325S0100000_35.l0;
            c1777080wEh.a.setImageBitmap(bitmap);
            c1777080wEh.g = true;
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS325S0100000_35 aObjectS325S0100000_35, Object obj) {
        Context context = (Context) aObjectS325S0100000_35.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS371S0100000_35(context, 26));
        return callScope.onDefault(new ARunnableS371S0100000_35(context, 27));
    }

    public static final Object invoke$4(AObjectS325S0100000_35 aObjectS325S0100000_35, Object obj) {
        MainProcessProxyActivity mainProcessProxyActivity = (MainProcessProxyActivity) aObjectS325S0100000_35.l0;
        Bundle bundle = (Bundle) obj;
        mainProcessProxyActivity.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openAwemeCamera callback ");
        sb.append(bundle);
        BdpLogger.i("MainProcessProxyActivity", StringBuilderCache.release(sb));
        mainProcessProxyActivity.c.callback(bundle);
        return null;
    }

    public static final Object invoke$0(AObjectS325S0100000_35 aObjectS325S0100000_35, Object obj) {
        HeaderBannerItemType headerBannerItemType;
        VideoCoverLayout videoProgressContainer;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue && (videoProgressContainer = ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).getVideoProgressContainer()) != null) {
            videoProgressContainer.g.setVisibility(0);
            videoProgressContainer.f.setVisibility(0);
            videoProgressContainer.setPlayState(true);
            if (!videoProgressContainer.h) {
                videoProgressContainer.h = true;
                InterfaceC1792860we9 interfaceC1792860we9 = videoProgressContainer.a;
                if (interfaceC1792860we9 != null) {
                    interfaceC1792860we9.LJ();
                }
                InterfaceC1792860we9 interfaceC1792860we92 = videoProgressContainer.a;
                if (interfaceC1792860we92 != null) {
                    interfaceC1792860we92.LIZLLL();
                }
            }
        }
        Function1<? super Boolean, Unit> function1 = ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).C;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        if (((ArrayList) ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).F).size() != 0 && !zBooleanValue) {
            C15WD c15wd = (C15WD) CollectionsKt___CollectionsKt.getOrNull(((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).F, 0);
            if (c15wd != null) {
                headerBannerItemType = c15wd.LIZ;
            } else {
                headerBannerItemType = null;
            }
            if (headerBannerItemType == HeaderBannerItemType.CoverVideo) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).F).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    } else {
                        if (i != 0) {
                        }
                        i = i2;
                    }
                    arrayList.add(next);
                    i = i2;
                }
                ((ArrayList) ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).F).clear();
                ((ArrayList) ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).F).addAll(arrayList);
                C15W6 bannerAdapter = ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).getBannerAdapter();
                if (bannerAdapter != null) {
                    bannerAdapter.LLLLL(arrayList, true);
                }
                DeepFeedProductHeaderView deepFeedProductHeaderView = (DeepFeedProductHeaderView) aObjectS325S0100000_35.l0;
                deepFeedProductHeaderView.b.setup(((ArrayList) deepFeedProductHeaderView.F).size());
                ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).setIgnoreAnimCall(false);
                ((DeepFeedProductHeaderView) aObjectS325S0100000_35.l0).LJFF();
            }
        }
        return Unit.INSTANCE;
    }
}
