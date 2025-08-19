package Y;

import X.AbstractC21647719h2;
import X.C1348690l5k;
import X.C1351500lAH;
import X.C1351660lAX;
import X.C1655810t56;
import X.C21626919dg;
import X.InterfaceC1659530tB6;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageStatus;
import com.ss.android.ugc.aweme.comment.CommentWatermarkServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentWatermarkService;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.CompilationPlayFinishExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.mix.component.FeedCompilationComponent;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import com.ss.android.ugc.tools.infosticker.view.internal.main1.InfoStickerListNewViewModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.CompletableEmitter;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class AObjectS84S0200000_29 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS84S0200000_29 aObjectS84S0200000_29, Object obj) {
        if (obj == MomentPageStatus.EMPTY || obj == MomentPageStatus.ERROR) {
            if (!((Ref.BooleanRef) aObjectS84S0200000_29.l0).element && !((CompletableEmitter) aObjectS84S0200000_29.l1).isDisposed()) {
                CompletableEmitter completableEmitter = (CompletableEmitter) aObjectS84S0200000_29.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("state:");
                sb.append(obj);
                completableEmitter.onError(new Exception(StringBuilderCache.release(sb)));
            }
            ((Ref.BooleanRef) aObjectS84S0200000_29.l0).element = true;
        }
    }

    public static final void onChanged$1(AObjectS84S0200000_29 aObjectS84S0200000_29, Object obj) {
        int iIntValue;
        String aid;
        Integer num = (Integer) obj;
        AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) aObjectS84S0200000_29.l0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (Intrinsics.areEqual("page_profile", abstractC21647719h2.getPagerNameByIndex(iIntValue))) {
            C21626919dg c21626919dg = (C21626919dg) aObjectS84S0200000_29.l1;
            String str = c21626919dg.d;
            Aweme aweme = c21626919dg.e;
            String str2 = "";
            if (aweme == null) {
                aid = "";
            } else {
                Intrinsics.checkNotNull(aweme);
                aid = aweme.getAid();
            }
            C1351660lAX.LIZIZ = str;
            if (aid != null) {
                str2 = aid;
            }
            C1351660lAX.LIZJ = str2;
            C1351660lAX.LIZ = SystemClock.uptimeMillis();
        }
    }

    public static final void onChanged$4(AObjectS84S0200000_29 aObjectS84S0200000_29, Object obj) {
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            InfoStickerListNewViewModel infoStickerListNewViewModel = (InfoStickerListNewViewModel) aObjectS84S0200000_29.l0;
            String creationId = ((EditStickerPanelScene) aObjectS84S0200000_29.l1).LLJLLIL().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            infoStickerListNewViewModel.al1(creationId, str);
        }
    }

    public static final void onChanged$6(AObjectS84S0200000_29 aObjectS84S0200000_29, Object obj) {
        List list = (List) obj;
        if (!((Ref.BooleanRef) aObjectS84S0200000_29.l0).element) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                InfoStickerListNewViewModel infoStickerListNewViewModel = (InfoStickerListNewViewModel) aObjectS84S0200000_29.l1;
                infoStickerListNewViewModel.l.observe(infoStickerListNewViewModel.e, new AObjectS166S0100000_29(infoStickerListNewViewModel, 259));
                ((Ref.BooleanRef) aObjectS84S0200000_29.l0).element = true;
            }
        }
    }

    public static final void onChanged$2(AObjectS84S0200000_29 aObjectS84S0200000_29, Object obj) {
        List<ImageUrlStruct> list;
        int i;
        int i2;
        C1655810t56 feedFamiliarVM;
        QLiveData<C1348690l5k> qLiveData;
        C1348690l5k c1348690l5k = (C1348690l5k) obj;
        Aweme currentAweme = ((FeedCompilationComponent) aObjectS84S0200000_29.l0).getCurrentAweme();
        if (currentAweme != null && (list = currentAweme.images) != null) {
            int size = list.size();
            if (c1348690l5k != null) {
                i = c1348690l5k.LIZ;
            } else {
                i = 0;
            }
            if (CompilationPlayFinishExperiment.LIZIZ()) {
                i2 = 0;
            } else {
                i2 = size / 2;
            }
            if (i >= i2) {
                IFeedViewHolder currentViewHolderP = ((InterfaceC1659530tB6) aObjectS84S0200000_29.l1).getCurrentViewHolderP();
                if (currentViewHolderP != null && (feedFamiliarVM = currentViewHolderP.getFeedFamiliarVM()) != null && (qLiveData = feedFamiliarVM.B) != null) {
                    qLiveData.removeObserver(aObjectS84S0200000_29);
                }
                ((FeedCompilationComponent) aObjectS84S0200000_29.l0).LJJZ(0, null);
            }
        }
    }

    public static final void onChanged$3(AObjectS84S0200000_29 aObjectS84S0200000_29, Object obj) {
        if (((PandaEventViewModel.PageVisibleChangedEvent) obj).isVisible()) {
            try {
                View view = ((C1351500lAH) aObjectS84S0200000_29.l0).f;
                if (view != null) {
                    FragmentActivity fragmentActivity = (FragmentActivity) aObjectS84S0200000_29.l1;
                    CommentWatermarkService.LIZ.getClass();
                    CommentWatermarkServiceImpl.LIZIZ().LIZ(WatermarkVersion.smooth_watermark, fragmentActivity, view);
                }
                if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).isProfileWaterMarkDebugOpen()) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(-16711936);
                    colorDrawable.setAlpha(20);
                    View view2 = ((C1351500lAH) aObjectS84S0200000_29.l0).f;
                    if (view2 != null) {
                        view2.setForeground(colorDrawable);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaWaterMark$initView$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "PandaWaterMark");
            }
        }
    }

    public static final void onChanged$5(AObjectS84S0200000_29 aObjectS84S0200000_29, Object obj) {
        List listEmptyList;
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            InfoStickerListNewViewModel infoStickerListNewViewModel = (InfoStickerListNewViewModel) aObjectS84S0200000_29.l0;
            List recommendDataList = (List) aObjectS84S0200000_29.l1;
            Intrinsics.checkNotNull(recommendDataList);
            int size = ((List) ((Pair) list.get(0)).getSecond()).size();
            infoStickerListNewViewModel.getClass();
            Intrinsics.checkNotNullParameter(recommendDataList, "recommendDataList");
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) recommendDataList);
            List list2 = (List) infoStickerListNewViewModel.a.getValue();
            if (list2 == null || (listEmptyList = CollectionsKt___CollectionsKt.drop(list2, size)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            mutableList.addAll(listEmptyList);
            infoStickerListNewViewModel.a.setValue(CollectionsKt___CollectionsKt.toList(mutableList));
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            mutableList2.set(0, new Pair(((Pair) mutableList2.get(0)).getFirst(), (List) aObjectS84S0200000_29.l1));
            ((InfoStickerListNewViewModel) aObjectS84S0200000_29.l0).j.postValue(CollectionsKt___CollectionsKt.toList(mutableList2));
        }
    }

    public AObjectS84S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
