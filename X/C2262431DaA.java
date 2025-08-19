package X;

import Y.ACallableS131S0200000_38;
import Y.AOSubscribeS55S1200000_48;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRelationLabelCache;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.PostReachModule;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: X.1DaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262431DaA extends AbsPostAwemeModel implements C0LMX, C19Q7 {
    public final AwemeListFragment.AwemeListCategory d;
    public final String e;
    public final String f;
    public final int g;
    public final int h;
    public int i;
    public final LinkedHashSet<String> j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4743m;
    public boolean n;

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJJJ() {
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isNewDataEmpty() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final int LJJ() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final int LJJI() {
        return this.f4743m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final String LJJIIJ() {
        T t2 = this.mData;
        if (t2 != 0) {
            return ((FeedItemList) t2).getHotSoonText();
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJIL() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).isHasLocateItem()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJL() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).getHotsoonHasMore() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((FeedItemList) t2).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        AwemeListFragment.AwemeListCategory awemeListCategory = this.d;
        if (awemeListCategory != null && awemeListCategory.type == 2) {
            C1DXG c1dxg = C1DXG.LIZ;
            List<Aweme> items = getItems();
            c1dxg.getClass();
            if (items != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : items) {
                    if (!((Aweme) obj).isDelete()) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            return null;
        }
        return getItems();
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        super.handleMsg(message);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJJIZ(FeedItemList feedItemList) {
        Message messageObtainMessage = this.mHandler.obtainMessage(0);
        messageObtainMessage.obj = feedItemList;
        super.handleMsg(messageObtainMessage);
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        LJJJJJ(this.mHandler, LJJJJJL(null));
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr == null) {
            return false;
        }
        if (objArr.length == 1) {
            return objArr[0] instanceof Integer;
        }
        if (objArr.length != 2 || !(objArr[0] instanceof Integer) || !(objArr[1] instanceof String)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        super.setItems(list);
        T t2 = this.mData;
        if (t2 == 0) {
            ?? feedItemList = new FeedItemList();
            feedItemList.setItems(list);
            this.mData = feedItemList;
            return;
        }
        ((FeedItemList) t2).setItems(list);
    }

    public C2262431DaA(AwemeListFragment.AwemeListCategory awemeListCategory) {
        this(awemeListCategory, AccountProxyService.userService().getCurUserId(), AccountProxyService.userService().getCurSecUserId());
        if (awemeListCategory != null) {
            boolean z = awemeListCategory.isMyProfile;
        } else {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("AwemeModel 初始化参数错误"));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final Observable<FeedItemList> LJIL(final String str) {
        ((C10J3) C19Q8.LIZ(AppContextManager.INSTANCE.getApplicationContext(), C10J3.class)).LIZ();
        return Observable.create(new ObservableOnSubscribe() { // from class: X.1DbD
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                FeedItemList feedItemListLJJJJIZL = this.LIZ.LJJJJIZL(str);
                if (feedItemListLJJJJIZL == null) {
                    feedItemListLJJJJIZL = new FeedItemList();
                }
                feedItemListLJJJJIZL.setHasMore(0);
                observableEmitter.onNext(feedItemListLJJJJIZL);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        this.i = 0;
        if (objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof String) {
                LJJJJJ(this.mHandler, LJJJJJL((String) obj));
                return;
            }
        }
        LJJJJJ(this.mHandler, LJJJJJL(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!checkParams(objArr)) {
            return false;
        }
        this.mIsLoading = true;
        this.mListQueryType = ((Integer) objArr[0]).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awememodel sendrequest queryType:");
        sb.append(this.mListQueryType);
        ALog.d("Net_Diag", StringBuilderCache.release(sb));
        int i = this.mListQueryType;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == Integer.MAX_VALUE) {
                        LJJJJJ(this.mHandler, LJJJJJL((String) objArr[1]));
                    }
                    return true;
                }
                loadMoreList(objArr);
                return true;
            }
            loadLatestList(objArr);
            return true;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((FeedItemList) t2).setInvalidItemCount(0);
        }
        System.currentTimeMillis();
        refreshList(objArr);
        return true;
    }

    public final File LJJJJ(String str) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null || !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.exists()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath());
        sb.append(File.separator);
        sb.append("aweme_publish");
        File file = new File(StringBuilderCache.release(sb));
        try {
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    return null;
                }
            }
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.mo.awe14", "cafioffirpagpo", "java/lang/SecurityException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getPath());
        sb2.append(File.separator);
        C2263821DcP c2263821DcP = C2263821DcP.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C2262451DaC.LIZ);
        sb3.append(str);
        sb2.append(c2263821DcP.LJIIIZ(StringBuilderCache.release(sb3)));
        return new File(sb2.toString());
    }

    public final FeedItemList LJJJJIZL(String str) {
        FeedItemList feedItemList;
        FileReader fileReader;
        String strLJ;
        File fileLJJJJ = LJJJJ(str);
        if (fileLJJJJ != null && fileLJJJJ.exists()) {
            synchronized (this) {
                try {
                    strLJ = FileUtils.LJ(fileLJJJJ, "UTF-8");
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.mo.awe14", "cacfeitlioffirpagpo", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    try {
                        fileReader = new FileReader(fileLJJJJ);
                        feedItemList = (FeedItemList) GsonProvider.CC.get().getGson().fromJson((Reader) fileReader, FeedItemList.class);
                    } catch (Exception e2) {
                        e = e2;
                        feedItemList = null;
                    }
                    try {
                        fileReader.close();
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.mo.awe14", "cacfeitlioffirpagpo", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return feedItemList;
                    }
                    return feedItemList;
                }
            }
            if (!TextUtils.isEmpty(strLJ)) {
                try {
                    return (FeedItemList) GsonProvider.CC.get().getGson().fromJson(strLJ, FeedItemList.class);
                } catch (JsonIOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pr.tab.mo.awe14", "cacfeitlioffirpagpo", "com/google/gson/JsonIOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return null;
                } catch (JsonSyntaxException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pr.tab.mo.awe14", "cacfeitlioffirpagpo", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    return null;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.pr.tab.mo.awe14", "cacfeitlioffirpagpo", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e6);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2262601DaR LJJJJJL(java.lang.String r23) {
        /*
            r22 = this;
            r0 = r22
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r1 = r0.d
            if (r1 != 0) goto L12
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "States Wrong 检查 AwemeModel状态"
            r1.<init>(r0)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r1)
            r0 = 0
            return r0
        L12:
            int r1 = r0.mListQueryType
            r5 = 1
            if (r1 == r5) goto L8e
            T r1 = r0.mData
            if (r1 == 0) goto L8e
            com.ss.android.ugc.aweme.feed.model.FeedItemList r1 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r1
            long r7 = r1.getMaxCursor()
        L21:
            int r4 = r0.mListQueryType
            if (r4 != r5) goto L8b
            int r9 = r0.g
        L27:
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r3 = r0.d
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r1 = com.ss.android.ugc.aweme.profile.ui.AwemeListFragment.AwemeListCategory.PublishMine
            r2 = 0
            if (r3 != r1) goto L46
            if (r4 != r5) goto L46
            boolean r1 = r0.n
            if (r1 == 0) goto L88
            r0.n = r2
            com.ss.android.ugc.aweme.service.IPerfService r1 = com.ss.android.ugc.aweme.service.PerfServiceImpl.LIZ()
            com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo r1 = r1.getDeviceTypeInfo()
            boolean r1 = r1.isPerformancePoor()
            if (r1 == 0) goto L88
            r9 = 9
        L46:
            r11 = r23
            if (r11 == 0) goto L74
            X.1DaR r3 = new X.1DaR
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r1 = r0.d
            int r4 = r1.type
            java.lang.String r5 = r0.e
            java.lang.String r6 = r0.f
            T r10 = r0.mData
            com.ss.android.ugc.aweme.feed.model.FeedItemList r10 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r10
            int r2 = r0.mListQueryType
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r1) goto L72
            r12 = 1
        L60:
            r13 = 0
            r15 = 0
            r17 = -1
            r21 = 0
            r14 = r13
            r19 = r17
            r3.<init>(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r17, r19, r21)
        L6d:
            boolean r0 = r0.k
            r3.LJIJ = r0
            return r3
        L72:
            r12 = 0
            goto L60
        L74:
            X.1DaR r3 = new X.1DaR
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r1 = r0.d
            int r4 = r1.type
            java.lang.String r5 = r0.e
            java.lang.String r6 = r0.f
            T r10 = r0.mData
            com.ss.android.ugc.aweme.feed.model.FeedItemList r10 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r10
            r11 = 0
            r12 = 0
            r3.<init>(r4, r5, r6, r7, r9, r10, r11, r12)
            goto L6d
        L88:
            int r9 = r0.g
            goto L46
        L8b:
            int r9 = r0.h
            goto L27
        L8e:
            r7 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2262431DaA.LJJJJJL(java.lang.String):X.1DaR");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        int i;
        T t2;
        String str;
        String imprId;
        ?? r12 = (FeedItemList) obj;
        if (r12 == 0) {
            String strRelease = "handleData FeedItemList is null";
            if (this.e != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleData FeedItemList is null");
                sb.append(" uid=");
                sb.append(this.e);
                strRelease = StringBuilderCache.release(sb);
            }
            if (this.d != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" mCategory.scene=");
                sb2.append(this.d.type);
                sb2.append(" mCategory.scene.isSelf=");
                sb2.append(this.d.isMyProfile);
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" mListQueryType=");
            sb3.append(this.mListQueryType);
            PandaLog.LIZIZ("AwemeModel", StringBuilderCache.release(sb3));
            return;
        }
        C1972707hK.LIZ.LJII(r12.getLogPb(), r12.getRequestId());
        r12.getFetchType();
        boolean zIsEmpty = CollectionUtils.isEmpty(r12.getItems());
        AwemeListFragment.AwemeListCategory awemeListCategory = this.d;
        int i2 = awemeListCategory.type;
        int size = 0;
        if (i2 == 0) {
            if (awemeListCategory.isMyProfile) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            List<Aweme> items = r12.getItems();
            if (items != null && !FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ(str)) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i3 = 0; i3 < items.size(); i3++) {
                    Aweme aweme = items.get(i3);
                    if (C21629519e6.LJJLIIIJLJLI(aweme)) {
                        List<StoryStruct> storyList = aweme.getStoryGroup().getStoryList();
                        if (storyList != null) {
                            for (int i4 = 0; i4 < storyList.size(); i4++) {
                                StoryStruct storyStruct = storyList.get(i4);
                                if (storyStruct != null && storyStruct.getStory() != null) {
                                    arrayList.add(storyStruct.getStory());
                                    z2 = true;
                                }
                            }
                        }
                    } else {
                        arrayList.add(aweme);
                    }
                }
                if (z2) {
                    r12.setItems(arrayList);
                }
            }
            int i5 = this.i;
            if (i5 < 3) {
                this.i = i5 + IHotSpotFeedService.CC.getHotspotLabelHelper().LIZIZ(3 - this.i, r12.getItems());
            }
            if (!CollectionUtils.isEmpty(r12.getItems())) {
                Iterator<Aweme> it = r12.getItems().iterator();
                while (it.hasNext()) {
                    Aweme next = it.next();
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    privacyPermissionService.LJIL(next, r12.getExtra());
                    if (privacyPermissionService.LIZ(next) && !C112O.LIZJ.getDisableProfileFeedCheck()) {
                        it.remove();
                        if (r12.getLogPb() != null) {
                            imprId = r12.getLogPb().getImprId();
                        } else {
                            imprId = null;
                        }
                        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" awemeId: ");
                        sb4.append(next.getAid());
                        sb4.append(" logID:");
                        sb4.append(imprId);
                        anonymousClass1164.LIZ(StringBuilderCache.release(sb4));
                    }
                }
            }
        } else if (i2 == 2) {
            T t3 = this.mData;
            if (t3 != 0) {
                ((FeedItemList) t3).setInvalidItemCount(r12.getInvalidItemCount());
                ((FeedItemList) this.mData).setInvalidItemText(r12.getInvalidItemText());
                ((FeedItemList) this.mData).setHidingInvalidItem(r12.getHidingInvalidItem());
                ((FeedItemList) this.mData).setIsClearInvalidItem(r12.getIsClearInvalidItem());
                ((FeedItemList) this.mData).setHotSoonText(r12.getHotSoonText());
                ((FeedItemList) this.mData).setHotsoonFilteredCount(r12.getHotsoonFilteredCount());
                ((FeedItemList) this.mData).setHotSearchGuideWord(r12.getHotSearchGuideWord());
                ((FeedItemList) this.mData).setHotsoonHasMore(r12.getHotsoonHasMore());
            }
            if (!CollectionUtils.isEmpty(r12.getInvalidItemIdList())) {
                this.j.addAll(r12.getInvalidItemIdList());
            }
        }
        if (!zIsEmpty) {
            if (r12.getFetchType() == 0) {
                z = true;
            } else {
                z = false;
            }
            AwemeListFragment.AwemeListCategory awemeListCategory2 = this.d;
            int i6 = awemeListCategory2.type;
            if (awemeListCategory2.isMyProfile) {
                i = 1000;
            } else {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            LJJJJLI(r12, z, i6, i);
            int i7 = this.mListQueryType;
            if (i7 != 1) {
                if (i7 != 4) {
                    if (i7 == Integer.MAX_VALUE) {
                    }
                } else {
                    r12.size();
                }
                this.l++;
                T t4 = this.mData;
                if (t4 != 0) {
                    size = ((FeedItemList) t4).size();
                }
                this.f4743m = size;
                if (i7 == Integer.MAX_VALUE) {
                    r12.size();
                }
                T t5 = this.mData;
                if (t5 == 0) {
                    this.mData = r12;
                } else {
                    if (CollectionUtils.isEmpty(((FeedItemList) t5).getItems())) {
                        ((FeedItemList) this.mData).setItems(r12.getItems());
                    } else {
                        ((FeedItemList) this.mData).getItems().addAll(LJJJJL(r12.getItems(), ((FeedItemList) this.mData).getItems()));
                    }
                    ((FeedItemList) this.mData).setMaxCursor(r12.getMaxCursor());
                    ((FeedItemList) this.mData).setHasMore(r12.getHasMore() & ((FeedItemList) this.mData).getHasMore());
                }
                if (this.d.isMyProfile && ((FeedItemList) this.mData).getItems().size() - r12.getItems().size() <= 10) {
                    C566650M4e.LIZLLL(this.d.type, r12.getHasMore(), r12.getItems().size(), r12.getMaxCursor(), r12.getMinCursor(), true);
                }
            } else {
                this.l = 1;
                this.f4743m = 0;
                this.mData = r12;
                AwemeListFragment.AwemeListCategory awemeListCategory3 = this.d;
                if (awemeListCategory3.isMyProfile) {
                    C566650M4e.LIZLLL(awemeListCategory3.type, r12.getHasMore(), r12.getItems().size(), r12.getMaxCursor(), r12.getMinCursor(), false);
                }
            }
            if (this.d == AwemeListFragment.AwemeListCategory.Collection && (t2 = this.mData) != 0) {
                ((FeedItemList) t2).setCursor(r12.getCursor());
                ((FeedItemList) this.mData).setMaxCursor(r12.getCursor());
            }
        } else {
            T t6 = this.mData;
            if (t6 != 0) {
                ((FeedItemList) t6).setHasMore(r12.getHasMore());
                if (this.d == AwemeListFragment.AwemeListCategory.Collection) {
                    ((FeedItemList) this.mData).setMaxCursor(r12.getCursor());
                    if (this.mListQueryType == 1) {
                        ((FeedItemList) this.mData).setItems(r12.getItems());
                    }
                } else {
                    ((FeedItemList) this.mData).setMaxCursor(r12.getMaxCursor());
                }
            } else {
                this.mData = r12;
            }
        }
        C410240Fw3.LIZ(((FeedItemList) this.mData).getItems());
    }

    public final void LJJJJJ(WeakHandler weakHandler, C2262601DaR c2262601DaR) {
        C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS131S0200000_38(c2262601DaR, this, 3), 0);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIIJJI(Aweme aweme, String str) {
        Observable.create(new AOSubscribeS55S1200000_48(this, str, aweme, 2)).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIILL(Aweme aweme, String str) {
        Observable.create(new AOSubscribeS55S1200000_48(this, str, aweme, 3)).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIIZILJ(String str, Collection collection) {
        if (!((ArrayList) collection).isEmpty()) {
            Observable.create(new AOSubscribeS55S1200000_48(this, str, collection, 4)).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    public static List<Aweme> LJJJJL(List<Aweme> list, List<Aweme> list2) {
        if (list != null && list2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Aweme aweme : list) {
                arrayList.add(aweme);
                Iterator<Aweme> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (TextUtils.equals(aweme.getAid(), it.next().getAid())) {
                            arrayList.remove(aweme);
                            break;
                        }
                    }
                }
            }
            return arrayList;
        }
        return list;
    }

    public static void LJJJJLL(FeedItemList feedItemList, int i) {
        if (feedItemList != null && feedItemList.getItems() != null && feedItemList.getItems().size() != 0) {
            AwemeService.LJIJI().LJIIZILJ(i, new ArrayList(feedItemList.getItems()));
        }
    }

    public final void LJJJJI(FeedItemList feedItemList, String str) {
        synchronized (this) {
            File fileLJJJJ = LJJJJ(str);
            if (fileLJJJJ == null) {
                return;
            }
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileLJJJJ));
                try {
                    outputStreamWriter.write(GsonProvider.CC.get().getGson().toJson(feedItemList));
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.mo.awe14", "capoli", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    FileWriter fileWriter = new FileWriter(fileLJJJJ);
                    GsonProvider.CC.get().getGson().toJson(feedItemList, fileWriter);
                    fileWriter.flush();
                    fileWriter.close();
                }
                outputStreamWriter.close();
                C2262461DaD.LJII(feedItemList);
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab.mo.awe14", "capoli", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007b A[PHI: r11
      0x007b: PHI (r11v2 int) = (r11v1 int), (r11v1 int), (r11v0 int) binds: [B:49:0x009e, B:51:0x00a4, B:38:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZI(com.ss.android.ugc.aweme.feed.model.Aweme r13, boolean r14) {
        /*
            r12 = this;
            r11 = 0
            if (r13 == 0) goto Lab
            java.lang.String r0 = r13.getAid()
            if (r0 == 0) goto Lab
            java.util.List r3 = r12.getItems()
            if (r3 != 0) goto L17
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r12.setItems(r3)
        L17:
            r4 = -1
            r5 = 0
            r10 = 0
        L1a:
            int r0 = r3.size()
            if (r5 >= r0) goto L6e
            java.lang.Object r2 = r3.get(r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            if (r2 == 0) goto L6b
            boolean r0 = r2.isTop()
            if (r0 != 0) goto L48
            long r8 = r13.getCreateTime()
            long r6 = r2.getCreateTime()
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 < 0) goto L48
            boolean r0 = X.C21629519e6.LJIILLIIL(r2)
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.profile.ui.AwemeListFragment$AwemeListCategory r0 = r12.d
            int r1 = r0.type
            r0 = 10
            if (r1 == r0) goto L4a
        L48:
            int r4 = r5 + 1
        L4a:
            java.lang.String r1 = r13.getAid()
            java.lang.String r0 = r2.getAid()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L64
            boolean r0 = r13.isStory()
            if (r0 == 0) goto L65
            boolean r0 = X.C1659540tB7.LIZJ(r2, r13)
            if (r0 == 0) goto L65
        L64:
            return r11
        L65:
            if (r10 != 0) goto L6b
            boolean r10 = X.C21629519e6.LJJIII(r2)
        L6b:
            int r5 = r5 + 1
            goto L1a
        L6e:
            if (r4 >= 0) goto L71
            r4 = 0
        L71:
            if (r14 == 0) goto L7c
            if (r10 != 0) goto L9d
            boolean r0 = X.C21629519e6.LJJIII(r13)
            if (r0 == 0) goto L9d
        L7b:
            r4 = r11
        L7c:
            r3.add(r4, r13)
            java.util.List<X.0Fwf> r0 = r12.mNotifyListeners
            java.util.Iterator r2 = r0.iterator()
        L85:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r1 = r2.next()
            X.0Fwf r1 = (X.InterfaceC410620Fwf) r1
            if (r1 == 0) goto L85
            boolean r0 = r1 instanceof X.InterfaceC1023640cdT
            if (r0 == 0) goto L85
            X.0cdT r1 = (X.InterfaceC1023640cdT) r1
            r1.onItemInserted(r3, r4)
            goto L85
        L9d:
            r11 = r4
            if (r10 == 0) goto L7b
            boolean r0 = X.C21629519e6.LJJIII(r13)
            if (r0 != 0) goto L7b
            int r4 = r11 + 1
            goto L7c
        La9:
            r0 = 1
            return r0
        Lab:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2262431DaA.LJJIIZI(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
    }

    public C2262431DaA(AwemeListFragment.AwemeListCategory awemeListCategory, String str, String str2) {
        this.j = new LinkedHashSet<>();
        this.k = false;
        this.n = true;
        new PostAwemeRepo();
        if (awemeListCategory == null) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("AwemeModel 初始化参数错误"));
        }
        this.d = awemeListCategory;
        this.e = str;
        this.f = str2;
        if (awemeListCategory != null) {
            int i = C16L1.LIZ[awemeListCategory.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.g = 20;
                        this.h = 12;
                        return;
                    } else {
                        this.g = AnonymousClass0002.LIZIZ;
                        this.h = AnonymousClass0002.LIZLLL;
                        return;
                    }
                }
                this.g = AnonymousClass0002.LIZ;
                this.h = AnonymousClass0002.LIZJ;
                return;
            }
            this.g = 12;
            this.h = 12;
            return;
        }
        this.g = 20;
        this.h = 12;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJIJJ(Aweme aweme, Aweme aweme2, String str) {
        if (getItems() == null || getItems().isEmpty() || aweme == null) {
            return false;
        }
        for (int i = 0; i < getItems().size(); i++) {
            Aweme aweme3 = getItems().get(i);
            if (TextUtils.equals(aweme3.getAid(), aweme.getAid())) {
                break;
            }
            if (TextUtils.equals(aweme3.getAid(), str) || C1659540tB7.LIZJ(aweme3, aweme)) {
                String aid = aweme3.getAid();
                for (int i2 = 0; i2 < getItems().size(); i2++) {
                    Aweme aweme4 = getItems().get(i2);
                    if (TextUtils.equals(aweme4.getAid(), aid) || C1659540tB7.LIZJ(aweme4, aweme)) {
                        if (aweme4.getStoryGroup() != null && aweme4.getStoryGroup().getTotal() >= 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" wrappedAwemeId: ");
                            sb.append(aweme4.getAid());
                            sb.append(" total: ");
                            sb.append(aweme4.getStoryGroup().getTotal());
                            sb.append(" deleteItem: ");
                            sb.append(aweme.getAid());
                            StringBuilderCache.release(sb);
                            C1659540tB7.LIZIZ(aweme4, aweme, aweme2);
                            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                                if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                                    ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemChanged(i2);
                                }
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" wrappedAwemeId ");
                            sb2.append(aweme4.getAid());
                            sb2.append(" deleteItem: ");
                            sb2.append(aweme.getAid());
                            StringBuilderCache.release(sb2);
                            C21629519e6.LIZIZ(getItems(), aweme4, this.mNotifyListeners);
                        }
                        return true;
                    }
                }
                return false;
            }
        }
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }

    public static void LJJJJLI(FeedItemList feedItemList, boolean z, int i, int i2) {
        int isTop;
        boolean z2;
        if (feedItemList != null && feedItemList.getItems() != null) {
            int size = feedItemList.getItems().size();
            for (int i3 = 0; i3 < size; i3++) {
                Aweme awemeLJIJ = feedItemList.getItems().get(i3);
                int i4 = i2 + i;
                if (z && C018X.LIZ) {
                    AwemeRelationLabelCache.LJ(i4, awemeLJIJ);
                }
                if (awemeLJIJ == null) {
                    isTop = -1;
                } else {
                    isTop = awemeLJIJ.getIsTop();
                }
                if (i == 10 && !PrivacyPermissionService.LIZIZ.LIZ(awemeLJIJ)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                PostReachModule postReachModule = awemeLJIJ.postReachModule;
                if (!awemeLJIJ.isSelfSee() && !awemeLJIJ.isProhibited()) {
                    if (!z2) {
                        awemeLJIJ = AwemeService.LJIJI().LLIIIZ(awemeLJIJ);
                    }
                } else if (!z2) {
                    awemeLJIJ = AwemeService.LJIJI().LJIJ(i, awemeLJIJ);
                }
                if (z) {
                    if (isTop >= 0) {
                        awemeLJIJ.setIsTop(isTop);
                    } else if (awemeLJIJ != null) {
                    }
                    awemeLJIJ.postReachModule = postReachModule;
                }
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(awemeLJIJ.getAid());
                sb.append(i4);
                iRequestIdServiceLJ.LIZJ(i3, StringBuilderCache.release(sb), feedItemList.getRequestId());
                feedItemList.getItems().set(i3, awemeLJIJ);
            }
        }
    }
}
