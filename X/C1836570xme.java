package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.FansPromptResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.IAction;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other.NewOtherGroupViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other.NewRecommendGroupViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other.OtherFakeUnfoldFullFansGroupViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other.OtherFansGroupPromptViewHolder;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836570xme extends BaseAdapter<OtherPublicGroup> implements InterfaceC1836620xmj {
    public IAction A;
    public RecyclerView B;
    public final Context x;
    public Function4<? super C1835810xlQ, ? super CheckMsgInfo, ? super OtherPublicGroup, ? super Integer, Unit> y;
    public String z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.mItems.size();
    }

    public static boolean LLLLZIL(String str) {
        return TextUtils.equals(str, "others_group_list");
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.B = recyclerView;
    }

    public C1836570xme(OtherPublicGroupActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = context;
        this.mItems = new ArrayList();
        setShowFooter(false);
        this.z = "";
    }

    @Override // X.InterfaceC1836620xmj
    public final void LJJJJIZL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (StringsKt__StringsKt.isBlank(msg)) {
            return;
        }
        DuxToast.showToast(this.x, msg, (Drawable) null);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        OtherPublicGroup otherPublicGroup = (OtherPublicGroup) this.mItems.get(i);
        if (otherPublicGroup != null) {
            return otherPublicGroup.LJIJ();
        }
        return 1;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1435605ct) {
            ((C1435605ct) holder).onAttachedToWindow();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1435605ct) {
            ((C1435605ct) holder).h2(i, (OtherPublicGroup) this.mItems.get(i));
        }
        MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("im_other_fans_group_activity");
        if (monitorDataLIZ != null) {
            monitorDataLIZ.endInViewHolder(this.B, i);
        }
    }

    @Override // X.InterfaceC1836620xmj
    public final void LLFF(FansPromptResponse fansPromptResponse, int i) {
        if (fansPromptResponse == null) {
            Context context = this.x;
            DuxToast.showToast(context, context.getString(R.string.__res_0x7f114a73), (Drawable) null);
            IMLog.LIZJ("handlePromptCreateGroupResult is null");
            return;
        }
        Integer numLJJLIIIJLJLI = fansPromptResponse.LJJLIIIJLJLI();
        if (numLJJLIIIJLJLI == null) {
            return;
        }
        int iIntValue = numLJJLIIIJLJLI.intValue();
        if (iIntValue != 0 && iIntValue != 2) {
            Context context2 = this.x;
            DuxToast.showToast(context2, context2.getString(R.string.__res_0x7f113dcd), (Drawable) null);
            return;
        }
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CreateGroupPrompt");
        C1436405d1 c1436405d1 = ((C1836640xml) obj).LJIJI;
        if (c1436405d1 != null) {
            c1436405d1.LIZJ(Boolean.TRUE);
        }
        notifyItemChanged(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        int i2 = C1836590xmg.e;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18fa, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1836590xmg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    int i3 = OtherFakeUnfoldFullFansGroupViewHolder.f;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18fb, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new OtherFakeUnfoldFullFansGroupViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                }
                int i4 = OtherFansGroupPromptViewHolder.g;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d19fc, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                OtherFansGroupPromptViewHolder otherFansGroupPromptViewHolder = new OtherFansGroupPromptViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                otherFansGroupPromptViewHolder.c = this.A;
                return otherFansGroupPromptViewHolder;
            }
            int i5 = NewRecommendGroupViewHolder.k;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a0b, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            NewRecommendGroupViewHolder newRecommendGroupViewHolder = new NewRecommendGroupViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            newRecommendGroupViewHolder.c = this.A;
            return newRecommendGroupViewHolder;
        }
        int i6 = NewOtherGroupViewHolder.l;
        Context context = this.x;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d19fd, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        NewOtherGroupViewHolder newOtherGroupViewHolder = new NewOtherGroupViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, context);
        newOtherGroupViewHolder.c = this.A;
        return newOtherGroupViewHolder;
    }

    @Override // X.InterfaceC1836620xmj
    public final void LJJJJJL(String msg, String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (i >= this.mItems.size()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the pos is ");
            sb.append(i);
            sb.append(" data size is ");
            sb.append(this.mItems.size());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        OtherPublicGroup otherPublicGroup = (OtherPublicGroup) this.mItems.get(i);
        if (otherPublicGroup != null) {
            otherPublicGroup.LJIL(3);
        }
        notifyItemChanged(i);
        if (LLLLZIL(enterFrom)) {
            DuxToast.showToast(this.x, msg, (Drawable) null);
        }
    }

    public final void LLLLZLL(CheckMsgInfo checkMsgInfo, Long l, String groupOwnerId, String groupOwnerSecUid, OtherPublicGroup fansGroup, int i) {
        String string;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(checkMsgInfo, "checkMsgInfo");
        Intrinsics.checkNotNullParameter(groupOwnerId, "groupOwnerId");
        Intrinsics.checkNotNullParameter(groupOwnerSecUid, "groupOwnerSecUid");
        Intrinsics.checkNotNullParameter(fansGroup, "fansGroup");
        C1836650xmm c1836650xmm = new C1836650xmm();
        c1836650xmm.LIZ.LIZIZ = checkMsgInfo;
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        C1836610xmi c1836610xmi = c1836650xmm.LIZ;
        c1836610xmi.getClass();
        c1836610xmi.LIZ = string;
        c1836650xmm.LIZ.LIZJ = groupOwnerId;
        c1836650xmm.LIZ.LIZLLL = groupOwnerSecUid;
        c1836650xmm.LIZ.LJ = fansGroup;
        String enterFrom = this.z;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1836610xmi c1836610xmi2 = c1836650xmm.LIZ;
        c1836610xmi2.getClass();
        c1836610xmi2.LJFF = enterFrom;
        Function4<? super C1835810xlQ, ? super CheckMsgInfo, ? super OtherPublicGroup, ? super Integer, Unit> function4 = this.y;
        C1836610xmi c1836610xmi3 = c1836650xmm.LIZ;
        c1836610xmi3.LJI = function4;
        c1836610xmi3.LJII = i;
        InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
        Context context = this.x;
        FragmentManager supportFragmentManager = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        }
        interfaceC1836980xnJJoin.LJI(supportFragmentManager, c1836610xmi3);
    }

    @Override // X.InterfaceC1836620xmj
    public final void LJJI(CheckMsgInfo checkMsgInfo, Long l, int i, boolean z, String groupOwnerId, String groupOwnerSecUid, OtherPublicGroup fansGroup, String enterFrom) {
        String str;
        OtherPublicGroup otherPublicGroup;
        Intrinsics.checkNotNullParameter(groupOwnerId, "groupOwnerId");
        Intrinsics.checkNotNullParameter(groupOwnerSecUid, "groupOwnerSecUid");
        Intrinsics.checkNotNullParameter(fansGroup, "fansGroup");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (i >= this.mItems.size()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the pos is ");
            sb.append(i);
            sb.append(" data size is ");
            sb.append(this.mItems.size());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        if (checkMsgInfo != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("joinResult ");
            sb2.append(checkMsgInfo);
            IMLog.i("OtherPublicGroupAdapter", StringBuilderCache.release(sb2));
            Integer statusCode = checkMsgInfo.getStatusCode();
            if (statusCode != null && (statusCode.intValue() == 7670 || statusCode.intValue() == 7819 || statusCode.intValue() == 7820 || statusCode.intValue() == 7821 || statusCode.intValue() == 7840 || statusCode.intValue() == 9006 || statusCode.intValue() == 9005 || statusCode.intValue() == 9011 || statusCode.intValue() == 9010 || statusCode.intValue() == 9007 || statusCode.intValue() == 9008)) {
                if (LLLLZIL(enterFrom) && checkMsgInfo.getEntryLimitInfos() != null) {
                    LLLLZLL(checkMsgInfo, l, groupOwnerId, groupOwnerSecUid, fansGroup, i);
                    return;
                }
                return;
            }
            if (statusCode != null) {
                if (statusCode.intValue() != 7507 && statusCode.intValue() != 7633) {
                    if (statusCode != null) {
                        if (statusCode.intValue() != 7516 && statusCode.intValue() != 7505 && statusCode.intValue() != 7630) {
                            if (statusCode != null) {
                                if (statusCode.intValue() != 7822 && statusCode.intValue() != 7823) {
                                    if (statusCode.intValue() == 7601) {
                                        OtherPublicGroup otherPublicGroup2 = (OtherPublicGroup) this.mItems.get(i);
                                        if (otherPublicGroup2 != null) {
                                            otherPublicGroup2.LJIL(4);
                                        }
                                        notifyItemChanged(i);
                                        if (!LLLLZIL(enterFrom)) {
                                            return;
                                        }
                                        DuxToast.showToast(this.x, checkMsgInfo.getStatusMsg(), (Drawable) null);
                                        return;
                                    }
                                    if (statusCode.intValue() == 0) {
                                        OtherPublicGroup otherPublicGroup3 = (OtherPublicGroup) this.mItems.get(i);
                                        if (otherPublicGroup3 != null) {
                                            otherPublicGroup3.LJIL(3);
                                        }
                                        notifyItemChanged(i);
                                        if (!LLLLZIL(enterFrom) || (otherPublicGroup = (OtherPublicGroup) this.mItems.get(i)) == null) {
                                            return;
                                        }
                                        otherPublicGroup.LIZ(this.x, z);
                                        return;
                                    }
                                    if (statusCode.intValue() == 7549) {
                                        String statusMsg = checkMsgInfo.getStatusMsg();
                                        if (statusMsg == null) {
                                            statusMsg = this.x.getString(R.string.__res_0x7f113dec);
                                            Intrinsics.checkNotNullExpressionValue(statusMsg, "getString(...)");
                                        }
                                        LJJJJJL(statusMsg, enterFrom, i);
                                        return;
                                    }
                                    if (statusCode.intValue() == 7841) {
                                        if (!LLLLZIL(enterFrom)) {
                                            return;
                                        }
                                        DuxToast.showToast(this.x, checkMsgInfo.getStatusMsg(), (Drawable) null);
                                        return;
                                    } else if (statusCode.intValue() == 8405) {
                                        return;
                                    }
                                } else {
                                    OtherPublicGroup otherPublicGroup4 = (OtherPublicGroup) this.mItems.get(i);
                                    if (otherPublicGroup4 != null) {
                                        otherPublicGroup4.LJIL(7);
                                    }
                                    notifyItemChanged(i);
                                    if (!LLLLZIL(enterFrom)) {
                                        return;
                                    }
                                    DuxToast.showToast(this.x, checkMsgInfo.getStatusMsg(), (Drawable) null);
                                    Integer statusCode2 = checkMsgInfo.getStatusCode();
                                    Intrinsics.checkNotNull(statusCode2);
                                    int iIntValue = statusCode2.intValue();
                                    if (iIntValue == 7822) {
                                        str = "ad_user";
                                    } else if (iIntValue == 7823) {
                                        str = "mutual_follow_like_user";
                                    } else {
                                        str = "";
                                    }
                                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                    c1849320y7D.LJJIFFI("notice_type", str);
                                    C1866710yZG.LJFF("forbidden_enter_group_notice_show", c1849320y7D.builder());
                                    return;
                                }
                            }
                        } else {
                            OtherPublicGroup otherPublicGroup5 = (OtherPublicGroup) this.mItems.get(i);
                            if (otherPublicGroup5 != null) {
                                otherPublicGroup5.LJIL(7);
                            }
                            notifyItemChanged(i);
                            if (!LLLLZIL(enterFrom)) {
                                return;
                            }
                            DuxToast.showToast(this.x, checkMsgInfo.getStatusMsg(), (Drawable) null);
                            return;
                        }
                    }
                } else {
                    OtherPublicGroup otherPublicGroup6 = (OtherPublicGroup) this.mItems.get(i);
                    if (otherPublicGroup6 != null) {
                        otherPublicGroup6.LJIL(5);
                    }
                    notifyItemChanged(i);
                    if (!LLLLZIL(enterFrom)) {
                        return;
                    }
                    DuxToast.showToast(this.x, checkMsgInfo.getStatusMsg(), (Drawable) null);
                    return;
                }
            }
            if (CommonExtKt.LIZLLL(checkMsgInfo.getStatusCode())) {
                IMLog.i("not toast for RealName");
            } else {
                if (!LLLLZIL(enterFrom)) {
                    return;
                }
                String statusMsg2 = checkMsgInfo.getStatusMsg();
                if (TextUtils.isEmpty(statusMsg2)) {
                    statusMsg2 = this.x.getString(R.string.__res_0x7f1145f0);
                }
                DuxToast.showToast(this.x, statusMsg2, (Drawable) null);
            }
        }
    }
}
