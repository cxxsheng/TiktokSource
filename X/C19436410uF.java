package X;

import Y.AObjectS175S0100000_38;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10uF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19436410uF extends BaseAdapter<Object> {
    public final Set<String> A;
    public RecyclerView B;
    public final LifecycleOwner x;
    public String y;
    public final HashSet<String> z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        super.clearData();
        this.mShowFooter = true;
        this.z.clear();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.mShowFooter) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C19436010uB) {
            ((C19436010uB) holder).k2();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void addData(final List<Object> list) {
        RecyclerView recyclerView = this.B;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            RecyclerView recyclerView2 = this.B;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.10uG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.addData(list);
                    }
                });
                return;
            }
            return;
        }
        super.addData(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        Object obj = this.mItems.get(i);
        if (obj instanceof ProfileVisitorStruct) {
            ProfileVisitorStruct profileVisitorStruct = (ProfileVisitorStruct) obj;
            if (profileVisitorStruct.getType() == 1 || profileVisitorStruct.getType() == 3) {
                return 10000;
            }
            return BuildConfig.VERSION_CODE;
        }
        return BuildConfig.VERSION_CODE;
    }

    public C19436410uF(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.x = owner;
        this.y = "personal_homepage";
        this.z = new HashSet<>();
        this.A = new LinkedHashSet();
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 557));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIZ(c08cqLIZ, new AObjectS175S0100000_38(this, 109));
        iUserService.LJ(c08cqLIZ, new AObjectS175S0100000_38(this, 110));
    }

    public final void LLLLZLL(String str, Function1<? super User, Unit> function1) {
        ProfileVisitorStruct profileVisitorStruct;
        User user;
        Iterable arrayList = this.mItems;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if ((obj instanceof ProfileVisitorStruct) && (profileVisitorStruct = (ProfileVisitorStruct) obj) != null && (user = profileVisitorStruct.getUser()) != null && Intrinsics.areEqual(user.getUid(), str)) {
                function1.invoke(user);
                return;
            }
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r4, int r5) {
        /*
            r3 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.List<T> r0 = r3.mItems
            java.lang.Object r2 = r0.get(r5)
            int r1 = r3.getBasicItemViewType(r5)
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r1 == r0) goto L2a
            r0 = 10002(0x2712, float:1.4016E-41)
            if (r1 != r0) goto L29
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct r2 = (com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct) r2
            boolean r0 = r4 instanceof X.C19436010uB
            if (r0 == 0) goto L29
            X.10uB r4 = (X.C19436010uB) r4
            if (r4 == 0) goto L29
            r4.h2(r2, r5)
        L29:
            return
        L2a:
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.android.ugc.aweme.profile.model.User r2 = (com.ss.android.ugc.aweme.profile.model.User) r2
            boolean r0 = r4 instanceof X.C1359050lMS
            if (r0 == 0) goto L29
            X.0lMS r4 = (X.C1359050lMS) r4
            if (r4 == 0) goto L29
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct r2 = (com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct) r2
            if (r2 == 0) goto L52
            int r1 = r2.getType()
            r0 = 1
            if (r1 != r0) goto L52
        L48:
            if (r0 == 0) goto L54
            java.lang.String r1 = "仅展示部分与你相关的主页访客"
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.a
            r0.setText(r1)
            return
        L52:
            r0 = 0
            goto L48
        L54:
            com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting r0 = com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting$FamiliarProfileVisitorTextConfig r0 = com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting.LIZ()
            java.lang.String r1 = r0.getBottomEmptyHint()
            if (r1 != 0) goto L6d
            com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting$FamiliarProfileVisitorTextConfig r0 = com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting.LIZIZ
            java.lang.String r1 = r0.getBottomEmptyHint()
            if (r1 != 0) goto L6d
            java.lang.String r1 = ""
        L6d:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.a
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19436410uF.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 10000) {
            if (i != 10002) {
                final View view = new View(parent.getContext());
                return new RecyclerView.ViewHolder(view) { // from class: X.10uH
                };
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b31, parent, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ch_);
            if (textView != null) {
                textView.setTypeface(textView.getTypeface(), 1);
            }
            LifecycleOwner lifecycleOwner = this.x;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C19436010uB c19436010uB = new C19436010uB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, lifecycleOwner, this.y);
            c19436010uB.w = this.A;
            return c19436010uB;
        }
        DmtTextView dmtTextView = new DmtTextView(parent.getContext());
        dmtTextView.setId(R.id.title);
        SceneContextHookUtil.setViewInvokePoint(dmtTextView, "com.ss.android.ugc.aweme.interaction.profilevisitor.adapter.ProfileVisitorAdapter.onCreateBasicViewHolder()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new ViewGroup.LayoutParams(-1, -2));
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(14.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060198));
        dmtTextView.setPadding(0, UnitUtils.dp2px(20.0d), 0, UnitUtils.dp2px(20.0d));
        return new C1359050lMS(dmtTextView);
    }

    public final void LLLLZIL(List list, Map map, boolean z) {
        if (list != null && !list.isEmpty()) {
            addData(LLLLZLLIL(list, map, z));
        }
    }

    public final List LLLLZLLIL(List list, Map map, boolean z) {
        Long lValueOf;
        C2008207n3 c2008207n3;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                User user = (User) it.next();
                String uid = user.getUid();
                if (uid != null && !this.z.contains(uid)) {
                    if (map != null && (c2008207n3 = (C2008207n3) map.get(uid)) != null) {
                        lValueOf = Long.valueOf(c2008207n3.LIZ);
                    } else {
                        lValueOf = null;
                    }
                    arrayList.add(new ProfileVisitorStruct(4, user, z, lValueOf));
                    this.z.add(uid);
                }
            }
        }
        return arrayList;
    }
}
