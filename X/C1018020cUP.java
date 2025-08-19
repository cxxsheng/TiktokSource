package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS9S1200000_23;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.delegate.decorator.DislikeDelegateDecorator;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.ugc.aweme.ChallengeCardStruct;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0cUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018020cUP extends C1018110cUY<List<? extends Aweme>> {
    public final int LIZJ;
    public final InterfaceC1477705jg LIZLLL;
    public final String LJ;
    public final C883750Yew LJFF;
    public final InterfaceC13396055z LJI;

    public C1018020cUP(int i, AbstractC1017750cTy abstractC1017750cTy, final InterfaceC1477705jg mOnClickListener, final String str, C883750Yew c883750Yew, InterfaceC13396055z interfaceC13396055z, C1017740cTx mTrendingBoardDataController, final C1017670cTq mChallengeCardDataController) {
        Intrinsics.checkNotNullParameter(mOnClickListener, "mOnClickListener");
        Intrinsics.checkNotNullParameter(mTrendingBoardDataController, "mTrendingBoardDataController");
        Intrinsics.checkNotNullParameter(mChallengeCardDataController, "mChallengeCardDataController");
        this.LIZJ = i;
        this.LIZLLL = mOnClickListener;
        this.LJ = str;
        this.LJFF = c883750Yew;
        this.LJI = interfaceC13396055z;
        ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(this, 631);
        final C926600a6x c926600a6x = new C926600a6x();
        aLambdaS906S0100000_22.invoke(c926600a6x);
        AbstractC1018060cUT abstractC1018060cUT = new AbstractC1018060cUT(c926600a6x) { // from class: X.0a6w
            public static final /* synthetic */ int LJ = 0;
            public final String LIZ;
            public final int LIZIZ;
            public final C883750Yew LIZJ;
            public final InterfaceC1477705jg LIZLLL;

            {
                Intrinsics.checkNotNullParameter(c926600a6x, "builder");
                String str2 = c926600a6x.LIZ;
                int i2 = c926600a6x.LIZIZ;
                C883750Yew c883750Yew2 = c926600a6x.LIZJ;
                InterfaceC1477705jg interfaceC1477705jg = c926600a6x.LIZLLL;
                this.LIZ = str2;
                this.LIZIZ = i2;
                this.LIZJ = c883750Yew2;
                this.LIZLLL = interfaceC1477705jg;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d26ae, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                String str2 = this.LIZ;
                return new C926510a6o(this.LIZIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZLLL, this.LIZJ, str2);
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i2, Object obj) {
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                return ((Aweme) items.get(i2)).isLive();
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
            @Override // X.AbstractC1018070cUU, X.AbstractC1018040cUR
            public final void LIZIZ(int i2, RecyclerView.ViewHolder holder, Object obj, List payload) {
                C926510a6o c926510a6o;
                IRoom liveRoom;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                Room room = null;
                if ((holder instanceof C926510a6o) && (c926510a6o = (C926510a6o) holder) != null) {
                    ?? r2 = (Aweme) items.get(i2);
                    if (r2 != 0 && (liveRoom = r2.getLiveRoom()) != null) {
                        room = AwemeUtilsKt.toRoom(liveRoom);
                    }
                    c926510a6o.x = room;
                    c926510a6o.u = false;
                    if (r2 != 0) {
                        c926510a6o.a = r2;
                        c926510a6o.P0 = true;
                        c926510a6o.q2();
                        c926510a6o.r = false;
                        c926510a6o.s = 0L;
                    }
                }
            }
        };
        C1018030cUQ c1018030cUQ = new C1018030cUQ();
        c1018030cUQ.LIZ = abstractC1018060cUT;
        c1018030cUQ.LIZLLL = i;
        c1018030cUQ.LIZJ = interfaceC13396055z;
        c1018030cUQ.LJ = str;
        c1018030cUQ.LIZIZ = abstractC1017750cTy;
        LIZIZ(new DislikeDelegateDecorator(c1018030cUQ));
        LIZIZ(new AbstractC1018060cUT(mChallengeCardDataController) { // from class: X.0cTp
            public final C1017670cTq LIZ;

            {
                Intrinsics.checkNotNullParameter(mChallengeCardDataController, "mChallengeCardDataController");
                this.LIZ = mChallengeCardDataController;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C984403mJ(parent);
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i2, Object obj) {
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                if (((Aweme) items.get(i2)).getChallengeCardStruct() != null) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1018070cUU, X.AbstractC1018040cUR
            public final void LIZIZ(int i2, RecyclerView.ViewHolder holder, Object obj, List payload) {
                String code;
                UrlModel urlModel;
                String str2;
                String str3;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if (holder instanceof C984403mJ) {
                    final C984403mJ c984403mJ = (C984403mJ) holder;
                    ChallengeCardStruct challengeCardStruct = ((Aweme) items.get(i2)).getChallengeCardStruct();
                    C1017670cTq dataController = this.LIZ;
                    c984403mJ.getClass();
                    Intrinsics.checkNotNullParameter(dataController, "dataController");
                    if (!dataController.LIZ) {
                        View itemView = c984403mJ.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        C928120a9P.LIZJ(itemView, false);
                        return;
                    }
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    View itemView2 = c984403mJ.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    C928120a9P.LIZJ(itemView2, true);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c984403mJ.itemView, R.id.xok);
                    String code2 = null;
                    if (textView != null) {
                        if (challengeCardStruct != null) {
                            str3 = challengeCardStruct.title;
                        } else {
                            str3 = null;
                        }
                        textView.setText(str3);
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c984403mJ.itemView, R.id.yb6);
                    if (textView2 != null) {
                        if (challengeCardStruct != null) {
                            str2 = challengeCardStruct.description;
                        } else {
                            str2 = null;
                        }
                        textView2.setText(str2);
                    }
                    if (challengeCardStruct != null && (urlModel = challengeCardStruct.cover) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c984403mJ.itemView, R.id.jdt));
                        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0cNM
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                                if (C1003020c6D.LIZ()) {
                                    c984403mJ.h2();
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                                c984403mJ.h2();
                            }
                        });
                    }
                    dataController.LIZIZ.storeLong("key_nearby_feed_topic_card_show", System.currentTimeMillis());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c984403mJ.itemView, new ACListenerS18S0200000_4(c984403mJ, challengeCardStruct, 284));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c984403mJ.itemView, R.id._2tq_res_0x7f0abb27);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS9S1200000_23(c984403mJ, challengeCardStruct, string, 0));
                    }
                    if (challengeCardStruct == null) {
                        return;
                    }
                    HashMap map = new HashMap();
                    map.put("enter_from", "homepage_fresh");
                    map.put("tag_id", challengeCardStruct.challengeId.toString());
                    map.put("tag_name", challengeCardStruct.title);
                    NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
                    if (cityBeanLJIIIZ != null && (code = cityBeanLJIIIZ.getCode()) != null) {
                        code2 = code;
                    } else {
                        NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
                        if (cityBeanLIZ != null) {
                            code2 = cityBeanLIZ.getCode();
                        }
                    }
                    map.put("poi_id", code2);
                    C1002310c54.LIZJ("nearby_hashtag_package_show", map);
                }
            }
        });
        LIZIZ(new AbstractC1018060cUT() { // from class: X.0cTo
            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d26c2, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1018150cUc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i2, Object obj) {
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                if (105 == ((Aweme) items.get(i2)).getAwemeType()) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
            @Override // X.AbstractC1018070cUU, X.AbstractC1018040cUR
            public final void LIZIZ(int i2, RecyclerView.ViewHolder holder, Object obj, List payload) {
                PoiLynxStruct poiLynxStruct;
                int dp;
                String lynxUrl;
                String rawData;
                PoiBizStruct poiBizStruct;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if (holder instanceof C1018150cUc) {
                    C1018150cUc c1018150cUc = (C1018150cUc) holder;
                    ?? r0 = (Aweme) items.get(i2);
                    c1018150cUc.a = r0;
                    if (r0 != 0 && (poiBizStruct = r0.getPoiBizStruct()) != null) {
                        poiLynxStruct = poiBizStruct.getPoiLynxStruct();
                    } else {
                        poiLynxStruct = null;
                    }
                    ViewGroup.LayoutParams layoutParams = c1018150cUc.i.getLayoutParams();
                    if (poiLynxStruct != null) {
                        dp = DimensUtilKt.getDp(Integer.valueOf(poiLynxStruct.getHeight()));
                    } else {
                        dp = -2;
                    }
                    layoutParams.height = dp;
                    if (poiLynxStruct != null) {
                        lynxUrl = poiLynxStruct.getLynxUrl();
                        rawData = poiLynxStruct.getRawData();
                    } else {
                        lynxUrl = null;
                        rawData = null;
                    }
                    c1018150cUc.i.setVisibility(8);
                    if (lynxUrl != null) {
                        c1018150cUc.i.setVisibility(0);
                        BulletContainerView bulletContainerView = c1018150cUc.i;
                        Uri uriOldToNew = BulletUriBuilder.oldToNew(lynxUrl);
                        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                        LynxInitDataWrapper lynxInitDataWrapper = new LynxInitDataWrapper();
                        if (rawData == null) {
                            rawData = "";
                        }
                        lynxInitDataWrapper.put("raw_data", rawData);
                        lynxInitDataWrapper.put("enter_from", "homepage_fresh");
                        lynxInitDataWrapper.put("force_theme", "dark");
                        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapper);
                        bulletContainerView.loadUri(uriOldToNew, null, contextProviderFactory, null);
                    }
                }
            }
        });
        LIZIZ(new AbstractC1018060cUT(mOnClickListener, str) { // from class: X.0a76
            public final InterfaceC1477705jg LIZ;
            public final String LIZIZ;

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d26e2, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C926680a75(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZIZ, this.LIZ);
            }

            {
                this.LIZ = mOnClickListener;
                this.LIZIZ = str;
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i2, Object obj) {
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                return ((Aweme) items.get(i2)).isPoiOperate();
            }

            @Override // X.AbstractC1018070cUU, X.AbstractC1018040cUR
            public final void LIZIZ(int i2, RecyclerView.ViewHolder holder, Object obj, List payload) {
                AbstractC926700a77 abstractC926700a77;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if ((holder instanceof C926680a75) && (abstractC926700a77 = (AbstractC926700a77) holder) != null) {
                    abstractC926700a77.x2((Aweme) items.get(i2), i2);
                }
            }
        });
        LIZIZ(new AbstractC1018060cUT(mOnClickListener, str) { // from class: X.0a7B
            public final InterfaceC1477705jg LIZ;
            public final String LIZIZ;

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d26e3, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C926730a7A(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZIZ, this.LIZ);
            }

            {
                this.LIZ = mOnClickListener;
                this.LIZIZ = str;
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i2, Object obj) {
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                return ((Aweme) items.get(i2)).isPoiRegion();
            }

            @Override // X.AbstractC1018070cUU, X.AbstractC1018040cUR
            public final void LIZIZ(int i2, RecyclerView.ViewHolder holder, Object obj, List payload) {
                AbstractC926700a77 abstractC926700a77;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if ((holder instanceof C926730a7A) && (abstractC926700a77 = (AbstractC926700a77) holder) != null) {
                    abstractC926700a77.x2((Aweme) items.get(i2), i2);
                }
            }
        });
        LIZIZ(new AbstractC1018060cUT() { // from class: X.0a78
            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2669, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new AbstractC926700a77(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0aBa
                    public final ViewGroup i;
                    public final SmartImageView j;
                    public final TextView k;
                    public final AvatarImageView l;

                    /* renamed from: m, reason: collision with root package name */
                    public final TextView f2726m;

                    @Override // X.AbstractC926700a77
                    public final void z2() {
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0__res_0x7f0a0498);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.i = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1b_res_0x7f0a049a);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.j = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1a_res_0x7f0a0499);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jqt);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.l = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ad_label);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        this.f2726m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:57:0x01af  */
                    @Override // X.AbstractC926700a77
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void x2(com.ss.android.ugc.aweme.feed.model.Aweme r19, int r20) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 441
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C929470aBa.x2(com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
                    }
                };
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i2, Object obj) {
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                return ((Aweme) items.get(i2)).isAdNearbyCard();
            }

            @Override // X.AbstractC1018070cUU, X.AbstractC1018040cUR
            public final void LIZIZ(int i2, RecyclerView.ViewHolder holder, Object obj, List payload) {
                AbstractC926700a77 abstractC926700a77;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if ((holder instanceof C929470aBa) && (abstractC926700a77 = (AbstractC926700a77) holder) != null) {
                    abstractC926700a77.x2((Aweme) items.get(i2), i2);
                }
            }
        });
        final C1018050cUS c1018050cUS = new C1018050cUS();
        c1018050cUS.LIZ = i;
        c1018050cUS.LIZIZ = mOnClickListener;
        c1018050cUS.LIZJ = str;
        AbstractC1018060cUT abstractC1018060cUT2 = new AbstractC1018060cUT(c1018050cUS) { // from class: X.0cUO
            public static final /* synthetic */ int LIZJ = 0;
            public final InterfaceC1477705jg LIZ;
            public final String LIZIZ;

            {
                Intrinsics.checkNotNullParameter(c1018050cUS, "builder");
                InterfaceC1477705jg interfaceC1477705jg = c1018050cUS.LIZIZ;
                String str2 = c1018050cUS.LIZJ;
                this.LIZ = interfaceC1477705jg;
                this.LIZIZ = str2;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d298b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                C1018130cUa c1018130cUa = new C1018130cUa(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZIZ, this.LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(c1018130cUa.itemView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cC3
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() throws JSONException {
                        C1006620cC1.LJFF();
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
                return c1018130cUa;
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i2, Object items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return true;
            }

            @Override // X.AbstractC1018070cUU, X.AbstractC1018040cUR
            public final void LIZIZ(int i2, RecyclerView.ViewHolder holder, Object obj, List payload) {
                C1018130cUa c1018130cUa;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if ((holder instanceof C1018130cUa) && (c1018130cUa = (C1018130cUa) holder) != null) {
                    c1018130cUa.x2(i2, (Aweme) items.get(i2), true);
                }
            }
        };
        C1018030cUQ c1018030cUQ2 = new C1018030cUQ();
        c1018030cUQ2.LIZ = abstractC1018060cUT2;
        c1018030cUQ2.LIZLLL = i;
        c1018030cUQ2.LIZJ = interfaceC13396055z;
        c1018030cUQ2.LJ = str;
        c1018030cUQ2.LIZIZ = abstractC1017750cTy;
        LIZIZ(new DislikeDelegateDecorator(c1018030cUQ2));
    }
}
