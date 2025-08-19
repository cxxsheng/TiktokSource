package X;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.experiment.ABTestMiniAPPPreloadAndroid;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeLogger$ListLogger;
import com.ss.android.ugc.aweme.notification.general.GeneralNotificationHolder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.15AU, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AU extends BaseAdapter<BaseNotice> implements InterfaceC1078180e3R {
    public final String A;
    public AlertDialog B;
    public InterfaceC205156159j C;
    public int x;
    public final FragmentActivity y;
    public int z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return super.getBasicItemCount() + 1;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLL(InterfaceC1512505pI loadMoreListener) {
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
        this.o = loadMoreListener;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<BaseNotice> list) {
        if (list == null) {
            return;
        }
        super.LLLLZI(LLLLZIL(list));
    }

    public final List<BaseNotice> LLLLZIL(List<? extends BaseNotice> list) {
        AlertDialog alertDialog = this.B;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (alertDialog.isShowing()) {
                AlertDialog alertDialog2 = this.B;
                Intrinsics.checkNotNull(alertDialog2);
                alertDialog2.dismiss();
            }
        }
        ArrayList arrayList = new ArrayList();
        for (BaseNotice baseNotice : list) {
            if (baseNotice.getGeneralNoticeStruct() != null) {
                arrayList.add(baseNotice);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1078180e3R
    public final void Y2(int i) {
        final int i2 = i - 1;
        AlertDialog alertDialog = this.B;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (alertDialog.isShowing()) {
                return;
            }
        }
        AlertDialogHelper alertDialogHelper = new AlertDialogHelper(this.y);
        FragmentActivity fragmentActivity = this.y;
        Intrinsics.checkNotNull(fragmentActivity);
        alertDialogHelper.setItems(new String[]{fragmentActivity.getResources().getString(R.string.__res_0x7f11230c)}, new DialogInterface.OnClickListener() { // from class: X.157N
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                String nid;
                C15AU c15au = this.a;
                int i4 = i2;
                int size = c15au.mItems.size();
                if (i4 >= 0 && i4 < size) {
                    BaseNotice baseNotice = (BaseNotice) c15au.mItems.get(i4);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Delete notice item(nid=");
                    Integer numValueOf = null;
                    if (baseNotice != null) {
                        nid = baseNotice.getNid();
                    } else {
                        nid = null;
                    }
                    sb.append(nid);
                    sb.append(", type=");
                    if (baseNotice != null) {
                        numValueOf = Integer.valueOf(baseNotice.getType());
                    }
                    sb.append(numValueOf);
                    sb.append(", position=");
                    sb.append(i4);
                    sb.append(')');
                    NoticeLogger$ListLogger.LIZ(StringBuilderCache.release(sb));
                    if (baseNotice != null) {
                        if (PlatformAbility.LIZIZ.getSocialNotice().LJLJLLL()) {
                            C158S.b.deleteNotice(baseNotice.getNid());
                        } else {
                            C158S.b.deleteNotice(baseNotice.getNid()).continueWith(new Continuation() { // from class: X.0Jj6
                                @Override // bolts.Continuation
                                public final Object then(Task<BaseResponse> task) {
                                    Intrinsics.checkNotNullParameter(task, "task");
                                    if (task.isCompleted()) {
                                        EventBusWrapper.post(new C504120Jj5());
                                        return null;
                                    }
                                    return null;
                                }
                            });
                        }
                    }
                    c15au.LLLLZLL(i4, baseNotice);
                }
                dialogInterface.dismiss();
            }
        });
        AlertDialog alertDialogCreate = alertDialogHelper.LIZ.create();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
        this.B = alertDialogCreate;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        C205137158q generalNoticeStruct;
        if (i == 0) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        if (this.C != null && (generalNoticeStruct = ((BaseNotice) this.mItems.get(i - 1)).getGeneralNoticeStruct()) != null) {
            return generalNoticeStruct.LJIIZILJ();
        }
        return super.getBasicItemViewType(i - 1);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) throws JSONException {
        String strLJIILIIL;
        C205137158q generalNoticeStruct;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof GeneralNotificationHolder) {
            GeneralNotificationHolder generalNotificationHolder = (GeneralNotificationHolder) holder;
            if (ABTestMiniAPPPreloadAndroid.LIZIZ) {
                BaseNotice baseNotice = generalNotificationHolder.j;
                if (baseNotice == null || (generalNoticeStruct = baseNotice.getGeneralNoticeStruct()) == null || (strLJIILIIL = generalNoticeStruct.LJIILIIL()) == null) {
                    strLJIILIIL = "";
                }
                if (C1482205kP.LIZIZ(strLJIILIIL)) {
                    String strLIZ = C1070420dqv.LIZ(strLJIILIIL);
                    PlatformAbility.LIZIZ.getMiniApp().preloadMiniApp(strLIZ);
                    IMLog.i(strLIZ);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<BaseNotice> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<BaseNotice> listLLLLZIL = LLLLZIL(list);
        int i = this.x;
        if (i == 64) {
            this.x = 1;
            Iterator it = ((ArrayList) LLLLZIL(list)).iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (!((BaseNotice) it.next()).hasRead) {
                    i2++;
                }
            }
            PlatformAbility.LIZIZ.getShare().enterLikeList(i2);
            this.x = i;
        }
        super.setData(listLLLLZIL);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060198);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
        AppCompatTextView appCompatTextView = new AppCompatTextView(parent.getContext());
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        appCompatTextView.setTextSize(13.0f);
        appCompatTextView.setText(R.string.__res_0x7f1150e6);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(parent.getContext());
        appCompatTextView2.setGravity(17);
        appCompatTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        appCompatTextView2.setTextSize(13.0f);
        appCompatTextView2.setText(R.string.__res_0x7f11226e);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.setEmptyView(appCompatTextView2);
        dmtStatusView.setBuilder(builderNewBuilder);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC205156159j interfaceC205156159j = this.C;
        Intrinsics.checkNotNull(interfaceC205156159j);
        RecyclerView.ViewHolder viewHolderCreateGeneralNotificationHolder = interfaceC205156159j.createGeneralNotificationHolder(parent, i);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1867490yaW c1867490yaW = C1867580yaf.LIZIZ;
        if (c1867490yaW.LIZ > 0) {
            int iHashCode = viewHolderCreateGeneralNotificationHolder.hashCode();
            c1867490yaW.LJFF.put(Integer.valueOf(iHashCode), new C1867600yah(iHashCode, (int) jCurrentTimeMillis2));
        }
        return viewHolderCreateGeneralNotificationHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, final int i) {
        BaseNotice baseNotice;
        int size;
        Intrinsics.checkNotNullParameter(holder, "holder");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = i - 1;
        if (i > 0) {
            baseNotice = (BaseNotice) this.mItems.get(i2);
            baseNotice.setShowingPosition(i2);
        } else {
            baseNotice = null;
        }
        InterfaceC205156159j interfaceC205156159j = this.C;
        if (interfaceC205156159j != null) {
            Intrinsics.checkNotNull(interfaceC205156159j);
            String str = this.A;
            List<T> list = this.mItems;
            if (list != 0) {
                size = list.size();
            } else {
                size = 0;
            }
            interfaceC205156159j.onBindBasicViewHolder(holder, baseNotice, str, i2, size, this.z);
        }
        C1867490yaW c1867490yaW = C1867580yaf.LIZIZ;
        if (c1867490yaW.LIZ > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            int iHashCode = holder.hashCode();
            int basicItemViewType = getBasicItemViewType(i);
            int i3 = (int) (jCurrentTimeMillis2 - jCurrentTimeMillis);
            C1867600yah c1867600yah = c1867490yaW.LJFF.get(Integer.valueOf(iHashCode));
            if (c1867600yah != null) {
                c1867600yah.LIZIZ = basicItemViewType;
                c1867600yah.LIZJ = i3;
                c1867600yah.LIZLLL = i;
            }
            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.159f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayoutManager linearLayoutManager;
                    int iFindLastVisibleItemPosition;
                    InterfaceC205156159j interfaceC205156159j2 = this.a.C;
                    RecyclerView.LayoutManager recyclerViewLayoutManager = null;
                    if (interfaceC205156159j2 != null) {
                        recyclerViewLayoutManager = interfaceC205156159j2.getRecyclerViewLayoutManager();
                    }
                    if ((recyclerViewLayoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) recyclerViewLayoutManager) != null) {
                        final int i4 = i;
                        C15AU c15au = this.a;
                        if (linearLayoutManager.getStackFromEnd()) {
                            iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        } else {
                            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        }
                        if (iFindLastVisibleItemPosition == i4) {
                            HashMap<String, String> map = C1867580yaf.LIZ;
                            final int i5 = c15au.x;
                            final int itemCount = c15au.getItemCount();
                            C1867490yaW c1867490yaW2 = C1867580yaf.LIZIZ;
                            if (c1867490yaW2.LIZ > 0) {
                                if ((c1867490yaW2.LIZLLL > 0 || itemCount == 0) && i5 == c1867490yaW2.LJ) {
                                    final long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    Task.callInBackground(new Callable() { // from class: X.0yag
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() throws JSONException {
                                            long j = jCurrentTimeMillis3;
                                            C1867490yaW c1867490yaW3 = C1867580yaf.LIZIZ;
                                            long j2 = j - c1867490yaW3.LIZ;
                                            if (j2 > 0) {
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObject.put("count", itemCount);
                                                jSONObject.put("group", i5);
                                                jSONObject.put("is_preload", c1867490yaW3.LJI);
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put("duration", j2);
                                                long j3 = c1867490yaW3.LIZIZ;
                                                long j4 = j3 - c1867490yaW3.LIZ;
                                                if (j3 > 0 && j4 > 0) {
                                                    jSONObject2.put("activity_create_duration", j4);
                                                }
                                                long j5 = c1867490yaW3.LIZJ;
                                                long j6 = j5 - c1867490yaW3.LIZ;
                                                if (j5 > 0 && j6 > 0) {
                                                    jSONObject2.put("get_data_duration", j6);
                                                }
                                                long j7 = c1867490yaW3.LIZLLL;
                                                long j8 = j7 - c1867490yaW3.LIZ;
                                                if (j7 > 0 && j8 > 0) {
                                                    jSONObject2.put("notify_duration", j8);
                                                }
                                                JSONObject jSONObject3 = new JSONObject();
                                                jSONObject3.put("group", i5);
                                                JSONObject jSONObject4 = new JSONObject();
                                                jSONObject4.put("startTs", C1867580yaf.LIZIZ(c1867490yaW3.LIZ));
                                                jSONObject4.put("activityOnCreateTs", C1867580yaf.LIZIZ(c1867490yaW3.LIZIZ));
                                                jSONObject4.put("getDataTs", C1867580yaf.LIZIZ(c1867490yaW3.LIZJ));
                                                jSONObject4.put("notifyDataSetChangeTs", C1867580yaf.LIZIZ(c1867490yaW3.LIZLLL));
                                                jSONObject4.put("endTs", C1867580yaf.LIZIZ(jCurrentTimeMillis3));
                                                jSONObject4.put("position", i4);
                                                JSONArray jSONArray = new JSONArray();
                                                Iterator<Map.Entry<Integer, C1867600yah>> it = c1867490yaW3.LJFF.entrySet().iterator();
                                                int i6 = 0;
                                                while (it.hasNext()) {
                                                    C1867600yah value = it.next().getValue();
                                                    value.getClass();
                                                    JSONObject jSONObject5 = new JSONObject();
                                                    jSONObject5.put("template", value.LIZIZ);
                                                    jSONObject5.put("createDuration", value.LIZ);
                                                    jSONObject5.put("bindDuration", value.LIZJ);
                                                    jSONObject5.put("position", value.LIZLLL);
                                                    jSONArray.put(i6, jSONObject5);
                                                    i6++;
                                                }
                                                jSONObject4.put("holders", jSONArray);
                                                jSONObject4.put("record_cost", System.currentTimeMillis() - jCurrentTimeMillis3);
                                                jSONObject3.put("stackTrace", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                                                ApmAgent.monitorEvent("enter_notice_list_event", jSONObject, jSONObject2, jSONObject3);
                                                HashMap map2 = new HashMap();
                                                Iterator<String> itKeys = jSONObject.keys();
                                                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                                while (itKeys.hasNext()) {
                                                    String next = itKeys.next();
                                                    map2.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                                                }
                                                Iterator<String> itKeys2 = jSONObject2.keys();
                                                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                                                while (itKeys2.hasNext()) {
                                                    String next2 = itKeys2.next();
                                                    map2.put(next2, JSONObjectProtectorUtils.getString(jSONObject2, next2));
                                                }
                                                HashMap<String, String> map3 = C1867580yaf.LIZ;
                                                map2.putAll(map3);
                                                map3.clear();
                                                C1866710yZG.LJFF("enter_notice_list_event", map2);
                                            }
                                            C1867490yaW c1867490yaW4 = C1867580yaf.LIZIZ;
                                            c1867490yaW4.LIZ = 0L;
                                            c1867490yaW4.LIZIZ = 0L;
                                            c1867490yaW4.LIZJ = 0L;
                                            c1867490yaW4.LIZLLL = 0L;
                                            c1867490yaW4.LJ = 0;
                                            c1867490yaW4.LJFF.clear();
                                            return Unit.INSTANCE;
                                        }
                                    });
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    public final void LLLLZLL(int i, BaseNotice baseNotice) {
        String stringExtra;
        if (this.mItems.size() == 1) {
            this.mItems.clear();
            notifyDataSetChanged();
            return;
        }
        this.mItems.remove(i);
        if (i == 1) {
            notifyDataSetChanged();
        } else {
            notifyItemRemoved(i + 1);
        }
        if (baseNotice != null) {
            HashMap map = new HashMap();
            map.put("scene_id", "1005");
            map.put("account_type", "");
            map.put("client_order", String.valueOf(i));
            map.put("action_type", "delete");
            if (baseNotice.getAtMe() != null) {
                AtMe atMe = baseNotice.getAtMe();
                Intrinsics.checkNotNull(atMe);
                if (atMe.getLabelType() == 11) {
                    map.put("fresh_tag", "tongxiang");
                }
            }
            FragmentActivity fragmentActivity = this.y;
            if (fragmentActivity == null || fragmentActivity.getIntent() == null || (stringExtra = this.y.getIntent().getStringExtra("rule_id")) == null) {
                stringExtra = "";
            }
            if (!TextUtils.isEmpty(stringExtra)) {
                map.put("rule_id", stringExtra);
            }
            if (!TextUtils.isEmpty(baseNotice.getLabelText())) {
                map.put("explain_relation", baseNotice.getLabelText());
            }
            if (Intrinsics.areEqual("", "fans") && Intrinsics.areEqual(baseNotice.getMobParams().get("is_raised"), ProfileManager.VERSION)) {
                map.put("is_raised", ProfileManager.VERSION);
            }
            if (Intrinsics.areEqual("", "sf_redpacket")) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getRelation().LJJJJZI();
                platformAbility.getRelation().LJIJJ();
                map.put("params_for_activity", "ug_activity");
            }
            Long lLJJJJJL = PlatformAbility.LIZIZ.getSocialNotice().LJJJJJL(baseNotice);
            if (lLJJJJJL != null) {
                map.put("group_id", String.valueOf(lLJJJJJL.longValue()));
            }
            C1866710yZG.LJFF("notification_message_inner_message", map);
        }
    }

    public C15AU(int i, int i2, FragmentActivity fragmentActivity, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.x = i;
        this.y = fragmentActivity;
        this.z = Math.max(0, i2);
        this.A = enterFrom;
    }
}
