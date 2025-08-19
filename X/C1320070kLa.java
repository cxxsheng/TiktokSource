package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.apm.ApmAgent;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSearchNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotConfigNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotInitNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNormalVideoNode;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320070kLa extends FopBaseViewModel {
    public final MutableLiveData<CopyOnWriteArrayList<HotSearchItem>> r;
    public final MutableLiveData s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<CopyOnWriteArrayList<HotSearchItem>> f3163t;
    public final MutableLiveData u;
    public FeedParam v;
    public HotSpotParam w;
    public boolean x;
    public InterfaceC1319930kLM y;
    public final MutableLiveData<List<HotSpotBoardTabStruct>> z;

    @Override // com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel
    public final boolean al1() {
        if (this.x) {
            return false;
        }
        InterfaceC1319930kLM interfaceC1319930kLM = this.y;
        if (interfaceC1319930kLM == null) {
            return true;
        }
        interfaceC1319930kLM.LIZLLL();
        return false;
    }

    public C1320070kLa() {
        MutableLiveData<CopyOnWriteArrayList<HotSearchItem>> mutableLiveData = new MutableLiveData<>();
        this.r = mutableLiveData;
        this.s = mutableLiveData;
        MutableLiveData<CopyOnWriteArrayList<HotSearchItem>> mutableLiveData2 = new MutableLiveData<>();
        this.f3163t = mutableLiveData2;
        this.u = mutableLiveData2;
        this.v = new FeedParam();
        this.w = new HotSpotParam();
        this.z = new MutableLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel
    public final boolean Zk1() {
        if (!Intrinsics.areEqual(this.v.getHotEnterMethod(), "push") || this.l.size() != 1) {
            if (this.c.size() <= 1 && this.l.size() <= 1) {
                String hotEnterMethod = this.v.getHotEnterMethod();
                if (Intrinsics.areEqual(hotEnterMethod, "general_search_aladdin") || Intrinsics.areEqual(this.w.getSource(), "general_search_aladdin") || this.w.isForbidChangeHotspot() || Intrinsics.areEqual(hotEnterMethod, "general_search_aladdin_more_hotspot")) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel
    public final AbstractC1320090kLc bl1() {
        Object next;
        boolean zEquals;
        Iterator<T> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                AbstractC1320090kLc abstractC1320090kLc = (AbstractC1320090kLc) next;
                if (this.x && this.w.getTimeLineItemType() == 0) {
                    String strLIZJ = abstractC1320090kLc.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.w.getKeyword());
                    sb.append('1');
                    zEquals = TextUtils.equals(strLIZJ, StringBuilderCache.release(sb));
                } else {
                    String strLIZJ2 = abstractC1320090kLc.LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.w.getKeyword());
                    sb2.append(this.w.getParentWord());
                    sb2.append('0');
                    zEquals = TextUtils.equals(strLIZJ2, StringBuilderCache.release(sb2));
                }
                if (zEquals) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (AbstractC1320090kLc) next;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel
    public final AbstractC1320230kLq el1() {
        InterfaceC1319930kLM interfaceC1319930kLM = this.y;
        if (interfaceC1319930kLM != null) {
            interfaceC1319930kLM.LJI();
            return new HotSpotConfigNode(this.y, this.w.getKeyword(), this.w.getSentenceId(), null);
        }
        if (C786970UnE.LIZ(this.w)) {
            return new HotSearchNode(this.v, this.w, true);
        }
        if (this.x && this.w.getTimeLineItemType() == 0) {
            String keyword = this.w.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
            String parentWord = this.w.getParentWord();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.w.getTimeLineItemAwemeId());
            sb.append(']');
            return new HotSpotNormalVideoNode(keyword, parentWord, StringBuilderCache.release(sb));
        }
        return new HotSpotInitNode(this.v, this.w);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel
    public final String dl1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String spotAid = aweme.getSpotAid();
        Intrinsics.checkNotNullExpressionValue(spotAid, "getSpotAid(...)");
        return spotAid;
    }

    public final void ql1(CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayList, boolean z) {
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            if (z) {
                C0QWN.LIZIZ(this.f3163t, copyOnWriteArrayList);
                CopyOnWriteArrayList<HotSearchItem> value = this.r.getValue();
                if (value != null) {
                    value.addAll(copyOnWriteArrayList);
                    return;
                }
                return;
            }
            C0QWN.LIZIZ(this.r, copyOnWriteArrayList);
        }
    }

    public final void pl1(int i, HotSearchItem hotSearchItem, String str) {
        String word;
        if (hotSearchItem == null) {
            word = this.w.getParentWord();
        } else {
            HotSearchItem parentWord = hotSearchItem.getParentWord();
            if (parentWord != null) {
                word = parentWord.getWord();
            } else {
                word = null;
            }
        }
        AbstractC1320090kLc abstractC1320090kLcGl1 = gl1(C1320040kLX.LIZ(i, str, word));
        if (abstractC1320090kLcGl1 == null) {
            return;
        }
        ml1(abstractC1320090kLcGl1);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel
    public final void jl1(AbstractC1320090kLc loadNode, List<? extends Aweme> list, int i, Object obj) throws JSONException {
        final String strRelease;
        Intrinsics.checkNotNullParameter(loadNode, "loadNode");
        Intrinsics.checkNotNullParameter(list, "list");
        super.jl1(loadNode, list, i, obj);
        int i2 = 0;
        C1077980e37.LIZ(HotSpotPageState.DATA_BACK, false);
        if (loadNode.LJ() == 3) {
            int size = list.size();
            if (size > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已展开");
                sb.append(size);
                sb.append("条视频");
                strRelease = StringBuilderCache.release(sb);
            } else if (size == 0) {
                strRelease = "没有更多内容了";
            } else {
                strRelease = "";
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03tR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!TextUtils.isEmpty(strRelease)) {
                        DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), strRelease, (Drawable) null);
                    }
                }
            });
            if (size >= 0) {
                JSONObject jSONObject = new JSONObject();
                if (size <= 0) {
                    i2 = 1;
                }
                jSONObject.put("error_code", i2);
                ApmAgent.monitorEvent("hot_video_unfold_success", jSONObject, null, null);
            }
        }
    }
}
