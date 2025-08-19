package X;

import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.replay.hdr.ReplayResolutionActionSheet;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeDefinitionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoRef;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1738706kg implements InterfaceC1739206kl, C07VH, InterfaceC18375071m, Observer<KVData> {
    public final ReplayFragmentScope a;
    public ReplayResolutionActionSheet b;
    public Disposable c;
    public VideoResolutionItem d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18375071m
    public final void Vy() {
        this.b = null;
        this.d = null;
    }

    @Override // X.InterfaceC1739206kl
    public final VideoResolutionItem getCurrentResolution() {
        return LIZIZ();
    }

    @Override // X.InterfaceC1739206kl
    public final void reset() {
        this.b = null;
        this.a.getDataCenter().removeObserver(this);
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
    }

    @Override // X.InterfaceC1739206kl
    public final void LIZ() {
        FragmentManager supportFragmentManager;
        ReplayResolutionActionSheet replayResolutionActionSheet;
        if (!C1739406kn.LIZ(this.a.getDataCenter())) {
            return;
        }
        LIZLLL(LIZIZ());
        FragmentActivity activityContext = this.a.getActivityContext();
        if (activityContext != null && (supportFragmentManager = activityContext.getSupportFragmentManager()) != null && (replayResolutionActionSheet = this.b) != null) {
            replayResolutionActionSheet.show(supportFragmentManager, "VSActionSheet");
        }
    }

    public final VideoResolutionItem LIZIZ() {
        VideoResolutionItem value;
        VideoStateInquirer videoStateInquirer;
        Resolution resolution;
        String string;
        InterfaceC1162704Zy<VideoResolutionItem> interfaceC1162704ZyPl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.a.getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162704ZyPl1 = replayDataContextLIZIZ.pl1()) != null) {
            value = interfaceC1162704ZyPl1.getValue();
        } else {
            value = null;
        }
        VideoContext videoContext = VideoContext.getVideoContext(this.a.getActivityContext());
        if (videoContext != null && (videoStateInquirer = videoContext.getVideoStateInquirer()) != null && (resolution = videoStateInquirer.getResolution()) != null && (string = resolution.toString(VideoRef.TYPE_VIDEO)) != null) {
            return C907870Zck.LIZIZ(string);
        }
        if (value != null) {
            return value;
        }
        return new VideoResolutionItem(null, null);
    }

    @Override // X.InterfaceC1739206kl
    public final void init() {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCl1;
        Observable<Integer> observableOnValueChanged;
        this.a.getDataCenter().observe("replay_switch_resolution_success", this);
        this.a.getDataCenter().observe("cmd_switch_resolution_fail", this);
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.a.getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtCl1 = replayDataContextLIZIZ.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 358), 189));
        } else {
            disposableSubscribe = null;
        }
        this.c = disposableSubscribe;
        LIZJ();
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(this.a.getDataCenter());
        if (interfaceC1679906bCLIZ != null) {
            interfaceC1679906bCLIZ.registerReplaySwitchListener(this, false);
        }
    }

    public final void LIZJ() {
        List<EpisodeDefinitionInfo> listEmptyList;
        InterfaceC1702406ep<InterfaceC1739106kk> interfaceC1702406epGl1;
        InterfaceC1739106kk value;
        String strLJII;
        String str;
        InterfaceC1162704Zy<Episode> episode;
        Episode value2;
        EpisodeVideo episodeVideo;
        this.d = LIZIZ();
        if (this.b == null) {
            ReplayResolutionActionSheet replayResolutionActionSheet = new ReplayResolutionActionSheet();
            final DataCenter dataCenter = this.a.getDataCenter();
            replayResolutionActionSheet.setDataCenter(dataCenter);
            DataCenter dataCenter2 = this.a.getDataCenter();
            ReplayDataContext.Q.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
            if (replayDataContextLIZIZ == null || (episode = replayDataContextLIZIZ.getEpisode()) == null || (value2 = episode.getValue()) == null || (episodeVideo = value2.video) == null || (listEmptyList = episodeVideo.videoDefinitionInfoList) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            int size = listEmptyList.size();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            int i = 0;
            for (Object obj : listEmptyList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                EpisodeDefinitionInfo episodeDefinitionInfo = (EpisodeDefinitionInfo) obj;
                C1736506kK c1736506kK = new C1736506kK();
                String definition = episodeDefinitionInfo.definition;
                Intrinsics.checkNotNullExpressionValue(definition, "definition");
                VideoResolutionItem videoResolutionItemLIZIZ = C907870Zck.LIZIZ(definition);
                c1736506kK.LJFF = videoResolutionItemLIZIZ;
                String name = videoResolutionItemLIZIZ.getName();
                String str2 = "";
                if (name == null) {
                    name = "";
                }
                c1736506kK.LIZ = name;
                String strMa = null;
                if (!TextUtils.isEmpty(LIZIZ().getName()) && (str = c1736506kK.LIZ) != null) {
                    String name2 = LIZIZ().getName();
                    if (name2 != null) {
                        str2 = name2;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                        c1736506kK.LIZJ = true;
                    }
                }
                c1736506kK.LIZIZ = (size - i) - 1;
                c1736506kK.LIZLLL = episodeDefinitionInfo.fps;
                c1736506kK.LJ = episodeDefinitionInfo.disable;
                InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
                if (interfaceC1819206xfLIZJ != null && (strLJII = interfaceC1819206xfLIZJ.LJII(this.a.getDataCenter())) != null) {
                    strMa = strLJII;
                } else {
                    C1704406f9 c1704406f9 = ReplayDataContext.Q;
                    DataCenter dataCenter3 = this.a.getDataCenter();
                    c1704406f9.getClass();
                    ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter3);
                    if (replayDataContextLIZIZ2 != null && (interfaceC1702406epGl1 = replayDataContextLIZIZ2.gl1()) != null && (value = interfaceC1702406epGl1.getValue()) != null) {
                        strMa = value.Ma();
                    }
                }
                c1736506kK.LJI = Intrinsics.areEqual(strMa, c1736506kK.LIZ);
                arrayList.add(c1736506kK);
                i = i2;
            }
            List<? extends C1734306jy> listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
            Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1736606kL.class);
            Intrinsics.checkNotNull(objProvideService);
            if (((InterfaceC1736606kL) objProvideService).LIZIZ() > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listReversed) {
                    if (((C1736506kK) obj2).LJ <= 0) {
                        arrayList2.add(obj2);
                    }
                }
                listReversed = arrayList2;
            }
            replayResolutionActionSheet.setMItems(listReversed);
            replayResolutionActionSheet.setMItemSelectedListener(new InterfaceC1735506kA() { // from class: X.06kh
                /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
                @Override // X.InterfaceC1735506kA
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(X.C1734306jy r14) {
                    /*
                        Method dump skipped, instructions count: 311
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1738806kh.LIZ(X.06jy):void");
                }
            });
            this.b = replayResolutionActionSheet;
        }
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        LIZJ();
    }

    public C1738706kg(ReplayFragmentScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    public final void LIZLLL(VideoResolutionItem videoResolutionItem) {
        ReplayResolutionActionSheet replayResolutionActionSheet;
        if (!TextUtils.isEmpty(videoResolutionItem.getName()) && (replayResolutionActionSheet = this.b) != null) {
            List<C1734306jy> mItems = replayResolutionActionSheet.getMItems();
            if (mItems == null) {
                mItems = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<C1734306jy> it = mItems.iterator();
            while (it.hasNext()) {
                it.next().LIZJ = false;
            }
            Iterator<C1734306jy> it2 = replayResolutionActionSheet.getMItems().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C1734306jy next = it2.next();
                if (TextUtils.equals(next.LIZ, videoResolutionItem.getName())) {
                    next.LIZJ = true;
                    break;
                }
            }
            ReplayResolutionActionSheet replayResolutionActionSheet2 = this.b;
            if ((replayResolutionActionSheet2 instanceof ReplayResolutionActionSheet) && replayResolutionActionSheet2 != null) {
                replayResolutionActionSheet2.refresh();
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        VideoResolutionItem videoResolutionItem;
        String name;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != 404958211) {
                if (iHashCode == 2137351275 && key.equals("cmd_switch_resolution_fail")) {
                    String name2 = LIZIZ().getName();
                    if (name2 == null) {
                        name2 = "";
                    }
                    C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.a.getDataCenter());
                    HashMap map = new HashMap();
                    map.put("definition", name2);
                    map.put(Scene.SCENE_SERVICE, "replay");
                    c1721806hxLIZ.LIZLLL("switch_resolution_fail", map, IRoom.class, C274780Aj3.class);
                    return;
                }
                return;
            }
            if (!key.equals("replay_switch_resolution_success") || (videoResolutionItem = (VideoResolutionItem) kVData.getData()) == null) {
                return;
            }
            String name3 = videoResolutionItem.getName();
            VideoResolutionItem videoResolutionItem2 = this.d;
            if (videoResolutionItem2 != null) {
                name = videoResolutionItem2.getName();
            } else {
                name = null;
            }
            if (TextUtils.equals(name3, name)) {
                return;
            }
            this.d = videoResolutionItem;
            LIZLLL(LIZIZ());
        }
    }
}
