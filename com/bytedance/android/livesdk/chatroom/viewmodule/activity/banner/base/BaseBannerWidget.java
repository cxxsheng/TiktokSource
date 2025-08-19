package com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base;

import X.AbstractC1614710s0o;
import X.AbstractC1614850s12;
import X.AbstractC1614980s1F;
import X.C1408260mdp;
import X.C1486510og2;
import X.C1614890s16;
import X.InterfaceC1614920s19;
import X.RunnableC964650b6K;
import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public abstract class BaseBannerWidget<M extends AbstractC1614850s12> extends AbstractC1614980s1F<AbstractC1614710s0o, ActivityTopBannerViewIntent, M> {
    public boolean b;
    public RunnableC964650b6K c;
    public String d = "";
    public InterfaceC1614920s19 e;
    public BaseHybridParamVo.HybridType f;
    public final GestureDetector g;

    public void Lg() {
    }

    @Override // X.AbstractC1614980s1F, X.AbstractC1614910s18, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void th(View view, String str, BannerInRoomCollection.BannerInfo bannerInfo) {
    }

    public void uh(View view, String str, String str2) {
    }

    public void vh(BannerInRoomCollection.BannerInfo bannerInfo) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BannerPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BannerPosition[] $VALUES;
        public static final BannerPosition BOTTOM_RIGHT;
        public static final BannerPosition TOP_RIGHT;

        public static EnumEntries<BannerPosition> getEntries() {
            return $ENTRIES;
        }

        public static BannerPosition[] values() {
            return (BannerPosition[]) $VALUES.clone();
        }

        static {
            BannerPosition bannerPosition = new BannerPosition("TOP_RIGHT", 0);
            TOP_RIGHT = bannerPosition;
            BannerPosition bannerPosition2 = new BannerPosition("BOTTOM_RIGHT", 1);
            BOTTOM_RIGHT = bannerPosition2;
            BannerPosition[] bannerPositionArr = {bannerPosition, bannerPosition2};
            $VALUES = bannerPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bannerPositionArr);
        }

        public static BannerPosition valueOf(String str) {
            return (BannerPosition) Enum.valueOf(BannerPosition.class, str);
        }

        public BannerPosition(String str, int i) {
        }
    }

    @Override // X.AbstractC1614910s18, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        super.onUnload();
        this.b = false;
        wh();
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.dataCenter), this.c);
        this.c = null;
    }

    public void wh() {
        InterfaceC1614920s19 interfaceC1614920s19 = this.e;
        if (interfaceC1614920s19 != null) {
            interfaceC1614920s19.release();
        }
        if (!C1408260mdp.LIZ.getValue().booleanValue()) {
            this.e = null;
        }
    }

    public BaseBannerWidget() {
        InterfaceC1614920s19 interfaceC1614920s19LIZ;
        if (new SSettingKey<Boolean>() { // from class: X.0Okm
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            interfaceC1614920s19LIZ = null;
        } else {
            interfaceC1614920s19LIZ = C1486510og2.LIZ();
        }
        this.e = interfaceC1614920s19LIZ;
        this.f = BaseHybridParamVo.HybridType.H5;
        final C1614890s16 c1614890s16 = (C1614890s16) this;
        this.g = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0s1R
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                c1614890s16.Lg();
                return false;
            }
        });
    }

    public final void Kg(Activity activity, final BannerInRoomCollection.BannerInfo bannerInfo) {
        String url;
        if (this.e == null) {
            this.e = C1486510og2.LIZ();
        }
        InterfaceC1614920s19 interfaceC1614920s19 = this.e;
        if (interfaceC1614920s19 != null) {
            String str = "";
            if (bannerInfo == null || (url = bannerInfo.getUrl()) == null) {
                url = "";
            }
            IBaseBrowserService.PageFinishedListener pageFinishedListener = new IBaseBrowserService.PageFinishedListener(this) { // from class: X.0s1M
                public final /* synthetic */ BaseBannerWidget<M> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageFinishedListener
                public final void onPageFinished(WebView webView, String url2) {
                    Intrinsics.checkNotNullParameter(webView, "webView");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    this.LIZ.th(webView, url2, bannerInfo);
                }
            };
            IBaseBrowserService.PageErrorListener pageErrorListener = new IBaseBrowserService.PageErrorListener(this) { // from class: X.0s1O
                public final /* synthetic */ BaseBannerWidget<M> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageErrorListener
                public final void onReceiveError(WebView webView, String url2, String msg) {
                    Intrinsics.checkNotNullParameter(webView, "webView");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BaseBannerWidget<M> baseBannerWidget = this.LIZ;
                    baseBannerWidget.b = true;
                    baseBannerWidget.uh(webView, url2, msg);
                }
            };
            String spm = getSpm();
            if (spm != null) {
                str = spm;
            }
            interfaceC1614920s19.LJII(activity, url, pageFinishedListener, pageErrorListener, str);
        }
        this.f = BaseHybridParamVo.HybridType.H5;
    }

    public final void xh(String str, JSONObject jSONObject) {
        InterfaceC1614920s19 interfaceC1614920s19;
        if (str != null && str.length() != 0 && jSONObject != null && (interfaceC1614920s19 = this.e) != null) {
            interfaceC1614920s19.sendJsEvent(str, jSONObject);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJsEvent-> eventName=");
        sb.append(str);
        ALogger.i("tag_banner_001", StringBuilderCache.release(sb));
    }
}
