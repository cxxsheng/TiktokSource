package X;

import Y.AObjectS284S0000000_28;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.choosemusic.MusicSearchStateViewModel;
import com.ss.android.ugc.aweme.choosemusic.adapter.BulletMusicPlayHelper;
import com.ss.android.ugc.aweme.choosemusic.bullet.MusicBulletDelegate;
import com.ss.android.ugc.aweme.choosemusic.searchmusic.impl.SearchMusicInfoEx;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.IAwemeMusicHandler;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.music.uipack.adapter.ChooseMusicRapidAdapter;
import com.ss.android.ugc.aweme.music.uipack.view.CheckableImageView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0kz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344560kz5 extends AbstractC1344790kzS {
    public static final C1333490khE LJIJJLI = new C1333490khE();
    public final Fragment LIZIZ;
    public final AbstractC1344640kzD LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final HashMap<String, LynxInitDataWrapper> LJII;
    public final C1344590kz8 LJIIIIZZ;
    public final C1344700kzJ LJIIIZ;
    public FrameLayout LJIIJ;
    public RecyclerView.Adapter<?> LJIIJJI;
    public RecyclerView LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public C1333560khL LJIIZILJ;
    public C1318760kJT LJIJ;
    public InterfaceC1344570kz6 LJIJI;
    public final boolean LJIJJ;

    @Override // X.AbstractC1344790kzS
    public final boolean LIZJ() {
        return this.LJIILLIIL;
    }

    @Override // X.AbstractC1344790kzS
    public final Integer LJ() {
        return Integer.valueOf(R.drawable.__res_0x7f0828cc);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIIL() {
        RecyclerView recyclerView = this.LJIIL;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIIJ() {
        C1318760kJT c1318760kJT = this.LJIJ;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.FALSE, "MUSIC_VISIBILITY");
        }
        InterfaceC1344570kz6 interfaceC1344570kz6 = this.LJIJI;
        if (interfaceC1344570kz6 != null) {
            interfaceC1344570kz6.onPause();
        }
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIIJJI() {
        C1318760kJT c1318760kJT = this.LJIJ;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "MUSIC_VISIBILITY");
        }
        InterfaceC1344570kz6 interfaceC1344570kz6 = this.LJIJI;
        if (interfaceC1344570kz6 != null) {
            interfaceC1344570kz6.onResume();
        }
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIIIZ() {
        InterfaceC1344570kz6 interfaceC1344570kz6LIZ;
        final FragmentActivity activity = this.LIZIZ.getActivity();
        if (activity == null) {
            return;
        }
        this.LJIJ = C1318760kJT.Yk1(ViewModelProviders.of(activity), this.LIZIZ);
        this.LIZIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(activity) { // from class: X.0khQ
            public final BulletMusicPlayHelper a;
            public DoubleBallLoadingDialog b;
            public final AObjectS284S0000000_28 c;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                DoubleBallLoadingDialog doubleBallLoadingDialog = this.b;
                if (doubleBallLoadingDialog != null) {
                    doubleBallLoadingDialog.dismiss();
                }
                this.b = null;
                BulletMusicPlayHelper bulletMusicPlayHelper = this.a;
                if (bulletMusicPlayHelper != null) {
                    bulletMusicPlayHelper.d.removeObserver(this.c);
                }
            }

            {
                AObjectS284S0000000_28 aObjectS284S0000000_28 = new AObjectS284S0000000_28(this, 0);
                this.c = aObjectS284S0000000_28;
                BulletMusicPlayHelper bulletMusicPlayHelper = (BulletMusicPlayHelper) ViewModelProviders.of(activity).get(BulletMusicPlayHelper.class);
                this.a = bulletMusicPlayHelper;
                bulletMusicPlayHelper.d.observe(activity, aObjectS284S0000000_28, false);
            }
        });
        IAwemeMusicHandler iAwemeMusicHandler = (IAwemeMusicHandler) ServiceManagerExt.getOrNull(IAwemeMusicHandler.class);
        if (iAwemeMusicHandler != null && (interfaceC1344570kz6LIZ = iAwemeMusicHandler.LIZ(this.LIZIZ)) != null) {
            interfaceC1344570kz6LIZ.LIZJ(this.LJIIIZ);
        } else {
            interfaceC1344570kz6LIZ = null;
        }
        this.LJIJI = interfaceC1344570kz6LIZ;
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJIIZ(boolean z) {
        this.LJIILLIIL = z;
    }

    @Override // X.AbstractC1344790kzS
    public final void LIZ(ChooseMusicRapidAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LJIIJJI = adapter;
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJIIJZLJL(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LJIIJ = container;
    }

    @Subscribe
    public final void updateMusicCollectStatus(C1344680kzH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // X.AbstractC1344790kzS
    public final void LJFF(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LJIIL = recyclerView;
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIIIIZZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LJIIL = null;
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIILIIL(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1344570kz6 interfaceC1344570kz6 = this.LJIJI;
        if (interfaceC1344570kz6 != null) {
            interfaceC1344570kz6.LJFF(holder);
        }
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIILJJIL(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1344570kz6 interfaceC1344570kz6 = this.LJIJI;
        if (interfaceC1344570kz6 != null) {
            interfaceC1344570kz6.LJI(holder);
        }
    }

    @Subscribe
    public final void updateMusicRawData(C1344690kzI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJJLI.getClass();
        throw null;
    }

    @Override // X.AbstractC1344790kzS
    public final void LIZIZ(boolean z) {
        C1D2B c1d2b;
        if (this.LJIJJ) {
            RecyclerView.Adapter<?> adapter = this.LJIIJJI;
            if ((adapter instanceof ChooseMusicRapidAdapter) && (c1d2b = (C1D2B) adapter) != null) {
                c1d2b.setShowFooter(z);
            }
        }
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJIJ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LJII.clear();
        LJIJJLI.LIZ.clear();
        this.LJIILL = keyword;
        C1333560khL c1333560khL = new C1333560khL();
        c1333560khL.LIZ = keyword;
        this.LJIIZILJ = c1333560khL;
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJIIZI(boolean z) {
        LiveData liveData;
        int i;
        InterfaceC1344570kz6 interfaceC1344570kz6;
        InterfaceC1344570kz6 interfaceC1344570kz62 = this.LJIJI;
        if (interfaceC1344570kz62 != null) {
            interfaceC1344570kz62.LJ(z);
        }
        MusicSearchStateViewModel musicSearchStateViewModel = (MusicSearchStateViewModel) this.LJI.getValue();
        if (musicSearchStateViewModel != null && (liveData = (LiveData) musicSearchStateViewModel.a.getValue()) != null) {
            if (z) {
                i = 0;
            } else {
                FrameLayout frameLayout = this.LJIIJ;
                if (frameLayout != null && (interfaceC1344570kz6 = this.LJIJI) != null) {
                    interfaceC1344570kz6.LIZ(frameLayout);
                }
                i = -1;
            }
            liveData.setValue(i);
        }
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIL(C1344580kz7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LIZLLL("log_pb", event.LIZLLL);
        c1ai2.LIZLLL("impr_id", this.LJIILIIL);
        c1ai2.LIZLLL("search_id", this.LJIILJJIL);
        c1ai2.LIZLLL("search_keyword", this.LJIILL);
        c1ai2.LIZLLL("enter_from", "search_music");
        c1ai2.LIZ(0, "is_aladdin");
        c1ai2.LIZLLL("token_type", "music");
        c1ai2.LIZLLL("search_result_id", event.LIZIZ);
        c1ai2.LIZ(event.LIZJ, "rank");
        c1ai2.LIZLLL("music_tag_info", GsonUtil.toJson(event.LJ));
        String str = event.LJFF;
        if (str != null) {
            c1ai2.LIZLLL("button_type", str);
        }
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3(event.LIZ, c1ai2.LIZ);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIJJLI(MusicBuzModel musicBuzModel, Integer num) {
        LJJIJIIJIL(musicBuzModel, num, "click_edit");
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJII(MusicBuzModel musicBuzModel, Integer num) {
        LJJIJIIJIL(musicBuzModel, num, "click_process_bar");
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIJI(MusicBuzModel musicBuzModel, Integer num) {
        if (musicBuzModel == null) {
            return;
        }
        LJJIJIIJIL(musicBuzModel, num, "click_cancel_edit");
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJIJIIJI(Object obj, boolean z) {
        BaseResponse baseResponse;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        String str = null;
        if ((obj instanceof AwemeSearchMusicList) && (baseResponse = (BaseResponse) obj) != null && (serverTimeExtra = baseResponse.extra) != null) {
            str = serverTimeExtra.logid;
        }
        if (z) {
            if (str == null) {
                str = "";
            }
            this.LJIILIIL = str;
            this.LJIILJJIL = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    @Override // X.AbstractC1344790kzS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r2, int r3) {
        /*
            r1 = this;
            r0 = 1
            if (r2 == r0) goto Lb
            X.0kzD r0 = r1.LIZJ
            r0.LIZ()
            r0 = 2
            if (r2 == r0) goto L1b
        Lb:
            kotlin.Lazy r0 = r1.LJFF
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.choosemusic.adapter.BulletMusicPlayHelper r0 = (com.ss.android.ugc.aweme.choosemusic.adapter.BulletMusicPlayHelper) r0
            if (r0 == 0) goto L18
            r0.Yk1(r3)
        L18:
            r0 = 3
            if (r2 == r0) goto L22
        L1b:
            X.0kz6 r0 = r1.LJIJI
            if (r0 == 0) goto L22
            r0.LIZIZ()
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1344560kz5.LJIILL(int, int):void");
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIILLIIL(int i, int i2) {
        C1D2A c1d2a;
        InterfaceC1344650kzE interfaceC1344650kzE;
        if (i != 1056 && i != 1024 && i != 1025 && i != 1026 && i != 1041 && i != 1027 && i != 1040) {
            RecyclerView.Adapter<?> adapter = this.LJIIJJI;
            if ((adapter instanceof ChooseMusicRapidAdapter) && (c1d2a = (C1D2A) adapter) != null && i2 + 6 >= c1d2a.getItemCount() && (interfaceC1344650kzE = c1d2a.g) != null) {
                interfaceC1344650kzE.loadMore();
            }
        }
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIJ(View cutView, CheckableImageView collectView) {
        Intrinsics.checkNotNullParameter(cutView, "cutView");
        Intrinsics.checkNotNullParameter(collectView, "collectView");
        Context context = cutView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, 6.0f);
        cutView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        Context context2 = collectView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDip2Px2 = (int) UIUtils.dip2Px(context2, 5.0f);
        collectView.setPadding(iDip2Px2, iDip2Px2, iDip2Px2, iDip2Px2);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0kzJ] */
    public C1344560kz5(Fragment fragment, C1344900kzd callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = fragment;
        this.LIZJ = callback;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(95));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 80));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 79));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 78));
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new C1344590kz8();
        this.LJIIIZ = new C0JY2() { // from class: X.0kzJ
            @Override // X.C0JY2
            public final void pauseMusic() {
                this.LIZ.LJIILL(3, 2);
                BulletMusicPlayHelper bulletMusicPlayHelper = (BulletMusicPlayHelper) this.LIZ.LJFF.getValue();
                if (bulletMusicPlayHelper != null) {
                    bulletMusicPlayHelper.a.setValue(new Pair<>(BulletMusicPlayHelper.f, GeckoXAdapter.INVALID_BUCKET_ID));
                }
            }

            @Override // X.C0JY2
            public final void LIZ(MusicModel musicModel, Integer num, String str, Map<String, Object> musicExtraParams) {
                ChooseMusicRapidAdapter chooseMusicRapidAdapter;
                InterfaceC2259321DOl interfaceC2259321DOl;
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
                C1344560kz5 c1344560kz5 = this.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                c1344560kz5.getClass();
                Music music = musicModel.getMusic();
                if (music != null) {
                    RecyclerView.Adapter<?> adapter = c1344560kz5.LJIIJJI;
                    if ((adapter instanceof ChooseMusicRapidAdapter) && (chooseMusicRapidAdapter = (ChooseMusicRapidAdapter) adapter) != null && (interfaceC2259321DOl = chooseMusicRapidAdapter.f11380m) != null) {
                        MusicBuzModel.Companion.getClass();
                        MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
                        musicBuzModelLIZ.setAddType(UGCMonitor.TYPE_VIDEO);
                        if (Intrinsics.areEqual(UGCMonitor.TYPE_VIDEO, UGCMonitor.TYPE_VIDEO)) {
                            musicBuzModelLIZ.setDocId(musicModel.getDocId());
                            musicBuzModelLIZ.setListItemId(musicModel.getAwemeId());
                        } else {
                            musicBuzModelLIZ.setDocId(music.getMid());
                            musicBuzModelLIZ.setListItemId(music.getMid());
                        }
                        musicBuzModelLIZ.setFromLynx(false);
                        Object obj = linkedHashMap.get("logExtra");
                        if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
                            if (!Intrinsics.areEqual(jSONObject.optString("search_result_id"), "")) {
                                musicBuzModelLIZ.setDocId(jSONObject.optString("search_result_id"));
                            }
                            if (!Intrinsics.areEqual(jSONObject.optString("list_item_id"), "")) {
                                musicBuzModelLIZ.setListItemId(jSONObject.optString("list_item_id"));
                            }
                            if (!Intrinsics.areEqual(jSONObject.optString("token_type"), "")) {
                                musicBuzModelLIZ.setTokenType(jSONObject.optString("token_type"));
                            }
                            if (!Intrinsics.areEqual(jSONObject.optString("add_type"), "")) {
                                musicBuzModelLIZ.setAddType(jSONObject.optString("add_type"));
                            }
                        }
                        interfaceC2259321DOl.sU(musicBuzModelLIZ, null, num);
                    }
                }
            }
        };
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIJJ = true;
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIJJ(int i, MusicBuzModel musicBuzModel) {
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LIZLLL("log_pb", musicBuzModel.getLogPbStr());
        c1ai2.LIZLLL("impr_id", this.LJIILIIL);
        c1ai2.LIZLLL("search_id", this.LJIILJJIL);
        c1ai2.LIZLLL("enter_from", "search_music");
        c1ai2.LIZLLL("music_id", musicBuzModel.getMusic().getMid());
        c1ai2.LIZLLL("creation_id", this.LIZ);
        c1ai2.LIZ(i, "order");
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("cancel_favourite_song", c1ai2.LIZ);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJ(int i, MusicBuzModel musicBuzModel) {
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LIZLLL("log_pb", musicBuzModel.getLogPbStr());
        c1ai2.LIZLLL("impr_id", this.LJIILIIL);
        c1ai2.LIZLLL("search_id", this.LJIILJJIL);
        c1ai2.LIZLLL("enter_from", "search_music");
        c1ai2.LIZLLL("music_id", musicBuzModel.getMusic().getMid());
        c1ai2.LIZLLL("creation_id", this.LIZ);
        c1ai2.LIZ(i, "order");
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("favourite_song", c1ai2.LIZ);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJIFFI(int i, MusicBuzModel musicBuzModel) {
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LIZLLL("log_pb", musicBuzModel.getLogPbStr());
        c1ai2.LIZLLL("impr_id", this.LJIILIIL);
        c1ai2.LIZLLL("search_id", this.LJIILJJIL);
        c1ai2.LIZLLL("search_keyword", this.LJIILL);
        c1ai2.LIZLLL("enter_from", "search_music");
        c1ai2.LIZLLL("music_id", musicBuzModel.getMusic().getMid());
        c1ai2.LIZ(i, "order");
        c1ai2.LIZLLL("creation_id", this.LIZ);
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("play_music", c1ai2.LIZ);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJIII(int i, MusicBuzModel musicBuzModel) {
        if (musicBuzModel == null) {
            return;
        }
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LIZLLL("log_pb", musicBuzModel.getLogPbStr());
        c1ai2.LIZLLL("impr_id", this.LJIILIIL);
        c1ai2.LIZLLL("enter_from", "search_music");
        c1ai2.LIZLLL("music_id", musicBuzModel.getMusic().getMid());
        c1ai2.LIZ(i, "order");
        c1ai2.LIZLLL("creation_id", this.LIZ);
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("show_music", c1ai2.LIZ);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJIIJ(MusicBuzModel musicBuzModel, Integer num) {
        if (musicBuzModel == null) {
            return;
        }
        LJJIJIIJIL(musicBuzModel, num, "click_add_music");
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LIZLLL("log_pb", musicBuzModel.getLogPbStr());
        c1ai2.LIZLLL("impr_id", this.LJIILIIL);
        c1ai2.LIZLLL("search_id", this.LJIILJJIL);
        c1ai2.LIZLLL("enter_from", "search_music");
        c1ai2.LIZLLL("music_id", musicBuzModel.getMusic().getMid());
        c1ai2.LIZJ(num, "order");
        c1ai2.LIZLLL("creation_id", this.LIZ);
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("add_music", c1ai2.LIZ);
    }

    @Override // X.AbstractC1344790kzS
    public final int LIZLLL(C0ZGB info, int i) {
        String schema;
        int iIntValue;
        Intrinsics.checkNotNullParameter(info, "info");
        if (!(info instanceof SearchMusicInfoEx)) {
            return 0;
        }
        SearchMusicInfoEx searchMusicInfoEx = (SearchMusicInfoEx) info;
        if (searchMusicInfoEx.LIZ.getCardType() == 999) {
            DynamicPatch dynamicPatch = searchMusicInfoEx.LIZ().getDynamicPatch();
            if (dynamicPatch == null || (schema = dynamicPatch.getSchema()) == null) {
                schema = "";
            }
            C1344590kz8 c1344590kz8 = this.LJIIIIZZ;
            c1344590kz8.getClass();
            if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "disable_recycle", false, 2, (Object) null)) {
                String strValueOf = String.valueOf(i);
                if (((LinkedHashMap) c1344590kz8.LIZIZ).get(strValueOf) == null) {
                    Map<String, Integer> map = c1344590kz8.LIZIZ;
                    int i2 = c1344590kz8.LIZJ;
                    c1344590kz8.LIZJ = i2 + 1;
                    map.put(strValueOf, Integer.valueOf(i2));
                }
                Object obj = ((LinkedHashMap) c1344590kz8.LIZIZ).get(strValueOf);
                Intrinsics.checkNotNull(obj);
                iIntValue = ((Number) obj).intValue();
            } else {
                if (((LinkedHashMap) c1344590kz8.LIZ).get(schema) == null) {
                    Map<String, Integer> map2 = c1344590kz8.LIZ;
                    int i3 = c1344590kz8.LIZJ;
                    c1344590kz8.LIZJ = i3 + 1;
                    map2.put(schema, Integer.valueOf(i3));
                }
                Object obj2 = ((LinkedHashMap) c1344590kz8.LIZ).get(schema);
                Intrinsics.checkNotNull(obj2);
                iIntValue = ((Number) obj2).intValue();
            }
            return iIntValue + 8192;
        }
        if (searchMusicInfoEx.LIZIZ()) {
            return 769;
        }
        ((C1DQS) this.LIZLLL.getValue()).e("choose_music ExtraInfoHelper getItemViewType unknown data type");
        return 0;
    }

    @Override // X.AbstractC1344790kzS
    public final void LJIIZILJ(String str, String str2, boolean z) {
        InterfaceC1344570kz6 interfaceC1344570kz6;
        FrameLayout frameLayout = this.LJIIJ;
        if (frameLayout != null && (interfaceC1344570kz6 = this.LJIJI) != null) {
            interfaceC1344570kz6.LJIIIZ(z, str, str2, frameLayout, this.LIZIZ);
        }
    }

    @Override // X.AbstractC1344790kzS
    public final RecyclerView.ViewHolder LJII(ViewGroup viewGroup, int i, RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (viewGroup == null) {
            return null;
        }
        if (i == 769) {
            InterfaceC1344570kz6 interfaceC1344570kz6 = this.LJIJI;
            if (interfaceC1344570kz6 == null) {
                return null;
            }
            return interfaceC1344570kz6.LJII(viewGroup, i, this.LJIIL, adapter);
        }
        if (i >= 8192) {
            RecyclerView recyclerView = this.LJIIL;
            if (recyclerView == null && (!(viewGroup instanceof RecyclerView) || (recyclerView = (RecyclerView) viewGroup) == null)) {
                return null;
            }
            int i2 = C1333570khM.h;
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new C1333570khM(new C0LYF(context), recyclerView);
        }
        C1DQS c1dqs = (C1DQS) this.LIZLLL.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("choose_music ExtraInfoHelper onCreateBasicViewHolder unknown type ");
        sb.append(i);
        c1dqs.e(StringBuilderCache.release(sb));
        return null;
    }

    public final void LJJIJIIJIL(MusicBuzModel musicBuzModel, Integer num, String str) {
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LIZLLL("log_pb", musicBuzModel.getLogPbStr());
        c1ai2.LIZLLL("impr_id", this.LJIILIIL);
        c1ai2.LIZLLL("search_id", this.LJIILJJIL);
        c1ai2.LIZLLL("search_result_id", musicBuzModel.getMusic().getMid());
        c1ai2.LIZLLL("enter_from", "search_music");
        c1ai2.LIZLLL("search_keyword", this.LJIILL);
        c1ai2.LIZLLL("token_type", "music");
        c1ai2.LIZ(0, "is_aladdin");
        c1ai2.LIZJ(num, "rank");
        c1ai2.LIZLLL("music_tag_info", GsonUtil.toJson(musicBuzModel.getMusic().getMusicTags()));
        c1ai2.LIZLLL("button_type", str);
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("search_result_click", c1ai2.LIZ);
    }

    @Override // X.AbstractC1344790kzS
    public final void LJJI(MusicBuzModel musicBuzModel, int i, long j, boolean z) {
        if (musicBuzModel == null) {
            return;
        }
        int duration = musicBuzModel.getMusic().getDuration() * 1000;
        C1AI2 c1ai2 = new C1AI2();
        c1ai2.LIZLLL("log_pb", musicBuzModel.getLogPbStr());
        c1ai2.LIZLLL("impr_id", this.LJIILIIL);
        c1ai2.LIZLLL("search_keyword", this.LJIILL);
        c1ai2.LIZLLL("enter_from", "search_music");
        c1ai2.LIZLLL("music_id", musicBuzModel.getMusic().getMid());
        c1ai2.LIZLLL("creation_id", this.LIZ);
        c1ai2.LIZ(duration, "time");
        c1ai2.LIZ(duration, "duration");
        c1ai2.LIZ(i, "order");
        c1ai2.LIZIZ(j, "stay_time");
        c1ai2.LIZ(z ? 1 : 0, "if_process_bar");
        IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("music_play_time", c1ai2.LIZ);
    }

    @Override // X.AbstractC1344790kzS
    public final boolean LJI(RecyclerView.ViewHolder viewHolder, Object data, int i, int i2, boolean z, boolean z2) {
        IBulletContainer iBulletContainer;
        String rawData;
        String strOptString;
        int i3 = i2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof SearchMusicInfoEx)) {
            return false;
        }
        if (this.LJIILLIIL) {
            i3--;
        }
        SearchMusicInfoEx searchMusicInfoEx = (SearchMusicInfoEx) data;
        String str = "";
        if (searchMusicInfoEx.LIZIZ()) {
            String implId = this.LJIILIIL;
            LogPbBean logPb = searchMusicInfoEx.LIZ().getLogPb();
            if (logPb == null) {
                logPb = new LogPbBean();
                logPb.setImprId(implId);
            }
            ItemMobParam.LJLIL.getClass();
            ItemMobParam itemMobParam = new ItemMobParam();
            itemMobParam.LJII = "search_music";
            itemMobParam.LJIIZILJ(implId);
            String imprId = logPb.getImprId();
            if (imprId != null) {
                implId = imprId;
            }
            Intrinsics.checkNotNullParameter(implId, "implId");
            itemMobParam.LJIILJJIL = implId;
            itemMobParam.LJIILL = logPb;
            String json = GsonUtil.toJson(logPb);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            itemMobParam.LJIILL(json);
            itemMobParam.LJIIZILJ = i3;
            String str2 = this.LJIILL;
            if (str2 != null) {
                str = str2;
            }
            itemMobParam.LJFF = str;
            itemMobParam.LJJJI = this.LIZ;
            InterfaceC1344570kz6 interfaceC1344570kz6 = this.LJIJI;
            if (interfaceC1344570kz6 != null) {
                interfaceC1344570kz6.LIZLLL(viewHolder, i, searchMusicInfoEx.LIZ(), z, itemMobParam);
            }
            return true;
        }
        if (searchMusicInfoEx.LIZ.getCardType() == 999 && (viewHolder instanceof C1333570khM)) {
            LogPbBean logPb2 = searchMusicInfoEx.LIZ().getLogPb();
            if (logPb2 == null) {
                logPb2 = new LogPbBean();
                logPb2.setImprId(this.LJIILJJIL);
            }
            C1333570khM c1333570khM = (C1333570khM) viewHolder;
            String str3 = this.LJIILIIL;
            c1333570khM.c = new C1333470khC(logPb2, str3, str3);
            c1333570khM.d = this.LJIIZILJ;
            String createId = this.LIZ;
            Intrinsics.checkNotNullParameter(createId, "createId");
            c1333570khM.e = createId;
            c1333570khM.g = z2;
            MusicModel music = searchMusicInfoEx.LIZ();
            HashMap<String, LynxInitDataWrapper> templateDataCache = this.LJII;
            Intrinsics.checkNotNullParameter(music, "music");
            Intrinsics.checkNotNullParameter(templateDataCache, "templateDataCache");
            String strValueOf = String.valueOf(i3);
            LynxInitDataWrapper lynxInitDataWrapperLIZ = templateDataCache.get(strValueOf);
            if (lynxInitDataWrapperLIZ == null) {
                Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TC
                }.getType();
                Gson gson = new Gson();
                DynamicPatch dynamicPatch = music.getDynamicPatch();
                if (dynamicPatch == null || (rawData = dynamicPatch.getRawData()) == null) {
                    rawData = "";
                }
                Map map = (Map) GsonProtectorUtils.fromJson(gson, rawData, type);
                LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                Intrinsics.checkNotNull(map);
                Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                companion.getClass();
                lynxInitDataWrapperLIZ = LynxInitDataWrapper.Companion.LIZ(mutableMap);
                JSONObject jSONObjectOptJSONObject = new JSONObject(map).optJSONObject("music");
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("mid")) != null) {
                    str = strOptString;
                }
                music.setMusicId(str);
            }
            if (c1333570khM.b != null) {
                c1333570khM.h2();
                MusicBulletDelegate musicBulletDelegate = c1333570khM.b;
                Intrinsics.checkNotNull(musicBulletDelegate);
                musicBulletDelegate.d = Integer.valueOf(i3);
                MusicBulletDelegate musicBulletDelegate2 = c1333570khM.b;
                if (musicBulletDelegate2 != null) {
                    musicBulletDelegate2.i = false;
                }
                Intrinsics.checkNotNull(musicBulletDelegate2);
                musicBulletDelegate2.LJJIJIL(lynxInitDataWrapperLIZ);
                templateDataCache.put(strValueOf, lynxInitDataWrapperLIZ);
                MusicBulletDelegate musicBulletDelegate3 = c1333570khM.b;
                if (musicBulletDelegate3 != null && (iBulletContainer = musicBulletDelegate3.g) != null) {
                    final LynxInitDataWrapper lynxInitDataWrapper = templateDataCache.get(strValueOf);
                    iBulletContainer.onEvent(new IEvent(lynxInitDataWrapper) { // from class: X.0kzC
                        public final LynxInitDataWrapper LIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return "__updateTemplateData";
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = lynxInitDataWrapper;
                        }
                    });
                }
                return true;
            }
            RecyclerView recyclerView = c1333570khM.a;
            View view = c1333570khM.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.choosemusic.bullet.BulletWrapperView");
            c1333570khM.b = new MusicBulletDelegate(recyclerView, (C0LYF) view);
            c1333570khM.h2();
            MusicBulletDelegate musicBulletDelegate4 = c1333570khM.b;
            Intrinsics.checkNotNull(musicBulletDelegate4);
            musicBulletDelegate4.LJJIJIL(lynxInitDataWrapperLIZ);
            templateDataCache.put(strValueOf, lynxInitDataWrapperLIZ);
            MusicBulletDelegate musicBulletDelegate5 = c1333570khM.b;
            Intrinsics.checkNotNull(musicBulletDelegate5);
            DynamicPatch dynamicPatch2 = music.getDynamicPatch();
            if (dynamicPatch2 == null) {
                dynamicPatch2 = new DynamicPatch();
            }
            Integer numValueOf = Integer.valueOf(i3);
            C1333470khC c1333470khC = c1333570khM.c;
            musicBulletDelegate5.LJJIIZI(dynamicPatch2, numValueOf);
            return true;
        }
        ((C1DQS) this.LIZLLL.getValue()).e("choose_music ExtraInfoHelper onBindBasicViewHolder unknown data type");
        return false;
    }
}
