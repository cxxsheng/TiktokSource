package X;

import X.C16H1;
import X.C20788016Gd;
import Y.AConsumerS129S0100000_42;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumStruct;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.RequestStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS123S1200000_42;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16H1, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16H1 extends ViewModel {
    public String B;
    public int C;
    public int E;
    public String F;
    public String G;
    public boolean c;
    public boolean h;
    public String r;
    public String a = "";
    public int b = 5;
    public final AlbumPageModel d = new AlbumPageModel();
    public final HashMap<String, AlbumPageModel> e = new HashMap<>();
    public final AlbumPageModel f = new AlbumPageModel();
    public final MutableLiveData<Integer> g = new MutableLiveData<>(0);
    public final MutableLiveData<AlbumPageStatus> i = new MutableLiveData<>();
    public PoiAlbumParams j = new PoiAlbumParams("", "", "", "", "", "", "", 0, "", false, null, null, "", false, 0, "", "", null, "", null, false, false, false, false, UGCMonitor.TYPE_PHOTO, null, false, false, false, "", true);
    public HashMap<String, AlbumPageInfo> k = new HashMap<>();
    public final MutableLiveData<List<TabInfo>> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public List<TabInfo> f4272m = CollectionsKt__CollectionsKt.emptyList();
    public String n = "";
    public final MutableLiveData<String> o = new MutableLiveData<>();
    public final C207622166f p = new C207622166f(0, null, null, 0);
    public final HashMap<String, Boolean> q = new HashMap<>();
    public final MutableLiveData<RequestStatus> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<String> f4273t = new MutableLiveData<>();
    public final HashMap<String, RequestStatus> u = new HashMap<>();
    public String v = "";
    public final MutableLiveData<RequestStatus> w = new MutableLiveData<>();
    public String x = "";
    public List<PhotoData> y = new ArrayList();
    public final MutableLiveData<PhotoData> z = new MutableLiveData<>();
    public final MutableLiveData<Boolean> A = new MutableLiveData<>();
    public final MutableLiveData<Boolean> D = new MutableLiveData<>();
    public final MutableLiveData<C16HE> H = new MutableLiveData<>();
    public final MutableLiveData<Boolean> I = new MutableLiveData<>();

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<List<C0CYE>> f4271J = new MutableLiveData<>();
    public final MutableLiveData<C16HE> K = new MutableLiveData<>();

    public final void Zk1() {
        AlbumPageModel albumPageModel = this.d;
        MutableLiveData<List<TabInfo>> tabInfo = this.l;
        HashMap<String, AlbumPageInfo> albumInfo = this.k;
        albumPageModel.getClass();
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        AlbumPageModel.PoiAlbumPageApi.LIZ.getClass();
        C1489380okf.LIZ().getAlbumDetail(20, this.j.getPoiId(), "00", 1, this.j.getPoiBackendType(), 0, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS265S0300000_42(this, (C16H1) tabInfo, (MutableLiveData<List<TabInfo>>) albumInfo, (HashMap<String, AlbumPageInfo>) 9), 83), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 422), 83));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel r0 = r13.d
            r0.getClass()
            X.16HZ r0 = com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel.PoiAlbumCommonInfoApi.LIZ
            r0.getClass()
            r0 = 0
            com.ss.android.ugc.aweme.framework.services.IRetrofitService r1 = com.ss.android.ugc.aweme.services.RetrofitService.createIRetrofitServicebyMonsterPlugin(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.app.api.Api.LIZIZ
            com.ss.android.ugc.aweme.framework.services.IRetrofit r1 = r1.createNewRetrofit(r0)
            java.lang.Class<com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel$PoiAlbumCommonInfoApi> r0 = com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel.PoiAlbumCommonInfoApi.class
            java.lang.Object r3 = r1.create(r0)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel$PoiAlbumCommonInfoApi r3 = (com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel.PoiAlbumCommonInfoApi) r3
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r13.j
            java.lang.String r4 = r0.getPoiId()
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r13.j
            java.lang.String r5 = r0.getPoiBackendType()
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r13.j
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r0.getPoiBundle()
            r9 = 0
            if (r0 == 0) goto La7
            java.lang.String r6 = r0.enterId
        L39:
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r13.j
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r0.getPoiBundle()
            if (r0 == 0) goto La5
            java.lang.String r7 = r0.enterMethod
        L43:
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r13.j
            java.lang.String r8 = r0.getEnterFrom()
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r13.j
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r0.getPoiBundle()
            if (r0 == 0) goto L53
            java.lang.String r9 = r0.awemeid
        L53:
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r13.j
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r0.getPoiBundle()
            if (r0 == 0) goto L7b
            java.lang.String r2 = r0.forwardParams
            if (r2 == 0) goto L7b
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<java.util.HashMap> r0 = java.util.HashMap.class
            java.lang.Object r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r2, r0)
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 == 0) goto L7b
            java.lang.String r0 = "sale_channel"
            java.lang.Object r10 = r1.get(r0)
            boolean r0 = r10 instanceof java.lang.String
            if (r0 == 0) goto L7b
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L7d
        L7b:
            java.lang.String r10 = ""
        L7d:
            r11 = 4
            r12 = 2
            io.reactivex.Observable r1 = r3.getAlbumCommonInfo(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS903S0100000_19 r2 = new kotlin.jvm.internal.ALambdaS903S0100000_19
            r0 = 555(0x22b, float:7.78E-43)
            r2.<init>(r13, r0)
            Y.AConsumerS129S0100000_42 r1 = new Y.AConsumerS129S0100000_42
            r0 = 83
            r1.<init>(r2, r0)
            r3.subscribe(r1)
            return
        La5:
            r7 = r9
            goto L43
        La7:
            r6 = r9
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16H1.al1():void");
    }

    public final void Yk1(final int i, final String tabId) {
        Integer nextOffset;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (this.e.get(tabId) == null) {
            this.e.put(tabId, new AlbumPageModel());
        }
        final AlbumPageModel albumPageModel = this.e.get(tabId);
        if (albumPageModel != null) {
            final HashMap<String, AlbumPageInfo> albumInfo = this.k;
            Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
            if (!albumPageModel.LIZ) {
                int iIntValue = 1;
                albumPageModel.LIZ = true;
                AlbumPageModel.PoiAlbumPageApi.LIZ.getClass();
                AlbumPageModel.PoiAlbumPageApi poiAlbumPageApiLIZ = C1489380okf.LIZ();
                String poiId = this.j.getPoiId();
                AlbumPageInfo albumPageInfo = albumInfo.get(tabId);
                if (albumPageInfo != null && (nextOffset = albumPageInfo.getNextOffset()) != null) {
                    iIntValue = nextOffset.intValue();
                }
                poiAlbumPageApiLIZ.getAlbumDetail(20, poiId, tabId, iIntValue, this.j.getPoiBackendType(), 0, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<AlbumStruct, Unit>() { // from class: com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel$requestAlbumInfo$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AlbumStruct albumStruct) {
                        List<String> photoDataForLynx;
                        List<PhotoData> photoData;
                        AlbumStruct albumStruct2 = albumStruct;
                        AlbumPageInfo albumPageInfoLJJLIIIJLJLI = albumStruct2.LJJLIIIJLJLI();
                        if (albumPageInfoLJJLIIIJLJLI != null) {
                            int i2 = i;
                            HashMap<String, AlbumPageInfo> map = albumInfo;
                            String str = tabId;
                            C16H1 c16h1 = this;
                            if (i2 != 1) {
                                if (i2 == 4) {
                                    List<PhotoData> photoData2 = albumPageInfoLJJLIIIJLJLI.getPhotoData();
                                    if (photoData2 != null) {
                                        for (Object obj : photoData2) {
                                            AlbumPageInfo albumPageInfo2 = map.get(str);
                                            if (albumPageInfo2 != null && (photoData = albumPageInfo2.getPhotoData()) != 0) {
                                                photoData.add(obj);
                                            }
                                        }
                                    }
                                    List<String> photoDataForLynx2 = albumPageInfoLJJLIIIJLJLI.getPhotoDataForLynx();
                                    if (photoDataForLynx2 != null) {
                                        for (Object obj2 : photoDataForLynx2) {
                                            AlbumPageInfo albumPageInfo3 = map.get(str);
                                            if (albumPageInfo3 != null && (photoDataForLynx = albumPageInfo3.getPhotoDataForLynx()) != 0) {
                                                photoDataForLynx.add(obj2);
                                            }
                                        }
                                    }
                                    AlbumPageInfo albumPageInfo4 = map.get(str);
                                    if (albumPageInfo4 != null) {
                                        albumPageInfo4.setHasMore(albumPageInfoLJJLIIIJLJLI.getHasMore());
                                    }
                                    AlbumPageInfo albumPageInfo5 = map.get(str);
                                    if (albumPageInfo5 != null) {
                                        albumPageInfo5.setNextOffset(albumPageInfoLJJLIIIJLJLI.getNextOffset());
                                    }
                                }
                            } else {
                                map.put(str, albumStruct2.LJJLIIIJLJLI());
                            }
                            HashMap<String, RequestStatus> map2 = c16h1.u;
                            RequestStatus requestStatus = RequestStatus.SUCCESS;
                            map2.put(str, requestStatus);
                            c16h1.f4273t.setValue(str);
                            EventBusWrapper.post(new C20788016Gd(str, requestStatus));
                        }
                        albumPageModel.LIZ = false;
                        return Unit.INSTANCE;
                    }
                }, 83), new AConsumerS129S0100000_42((Function1) new ALambdaS123S1200000_42(this, tabId, albumPageModel, 8), 83));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1(final int r15, final boolean r16) {
        /*
            r14 = this;
            com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel r12 = r14.f
            X.166f r13 = r14.p
            r12.getClass()
            java.lang.String r0 = "videoInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r0 = r12.LIZIZ
            if (r0 != 0) goto L94
            r0 = 1
            r12.LIZIZ = r0
            X.0okf r0 = com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel.PoiAlbumPageApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel$PoiAlbumPageApi r4 = X.C1489380okf.LIZ()
            r5 = 20
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r14.j
            java.lang.String r6 = r0.getPoiId()
            java.lang.String r7 = ""
            int r8 = r13.LIZIZ()
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r14.j
            java.lang.String r9 = r0.getPoiBackendType()
            r10 = 1
            com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams r0 = r14.j
            java.util.List r0 = r0.getPhotoPageTabList()
            if (r0 == 0) goto L61
            java.util.Iterator r3 = r0.iterator()
        L3d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.poi.model.AlbumTabListModel r0 = (com.ss.android.ugc.aweme.poi.model.AlbumTabListModel) r0
            java.lang.Integer r0 = r0.getTabType()
            if (r0 == 0) goto L3d
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L3d
        L57:
            com.ss.android.ugc.aweme.poi.model.AlbumTabListModel r2 = (com.ss.android.ugc.aweme.poi.model.AlbumTabListModel) r2
            if (r2 == 0) goto L61
            java.lang.String r11 = r2.getItemIdList()
            if (r11 != 0) goto L63
        L61:
            java.lang.String r11 = ""
        L63:
            io.reactivex.Observable r1 = r4.getAlbumDetail(r5, r6, r7, r8, r9, r10, r11)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel$requestVideoInfo$2 r11 = new com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel$requestVideoInfo$2
            r11.<init>()
            Y.AConsumerS129S0100000_42 r3 = new Y.AConsumerS129S0100000_42
            r0 = 83
            r3.<init>(r11, r0)
            kotlin.jvm.internal.ALambdaS515S0200000_42 r2 = new kotlin.jvm.internal.ALambdaS515S0200000_42
            r0 = 75
            r2.<init>(r14, r12, r0)
            Y.AConsumerS129S0100000_42 r1 = new Y.AConsumerS129S0100000_42
            r0 = 83
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
        L94:
            return
        L95:
            r2 = 0
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16H1.bl1(int, boolean):void");
    }
}
