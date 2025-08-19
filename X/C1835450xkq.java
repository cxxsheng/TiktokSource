package X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ImGroupSettingApi;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupOperateResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.OperateInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835450xkq extends ViewModel {
    public static final /* synthetic */ int n = 0;
    public final Context a;
    public Long b;
    public boolean c;
    public Conversation d;
    public long e;
    public boolean f;
    public String g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<List<OperateInfo>> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3804m;

    public C1835450xkq(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.g = "";
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f3804m = new MutableLiveData<>();
    }

    public final void cl1(final int i) {
        long jLongValue;
        RequestControl.ControlType controlType = RequestControl.ControlType.CancelThis;
        ImGroupSettingApi.LIZ.getClass();
        ImGroupSettingApi imGroupSettingApiLIZ = ImGroupSettingApi.Companion.LIZ();
        Long l = this.b;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C1831510xeU.LIZJ(imGroupSettingApiLIZ.getOperateInfo(Long.valueOf(jLongValue), Long.valueOf(this.e)), new ApiObserver<GroupOperateResponse>() { // from class: X.0xks
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                if (i == 0) {
                    C1835450xkq c1835450xkq = this;
                    c1835450xkq.h.setValue(Boolean.FALSE);
                    c1835450xkq.l.setValue(Boolean.TRUE);
                    C1835450xkq.al1(0, e);
                    return;
                }
                C1835450xkq c1835450xkq2 = this;
                c1835450xkq2.i.setValue(Boolean.FALSE);
                c1835450xkq2.f3804m.setValue(Boolean.TRUE);
                C1835450xkq.al1(1, e);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GroupOperateResponse groupOperateResponse) {
                GroupOperateResponse groupOperateResponse2 = groupOperateResponse;
                if (i == 0) {
                    C1835450xkq c1835450xkq = this;
                    if (groupOperateResponse2 == null) {
                        c1835450xkq.h.setValue(Boolean.FALSE);
                        c1835450xkq.l.setValue(Boolean.TRUE);
                        C1835450xkq.al1(0, null);
                        return;
                    } else {
                        c1835450xkq.h.setValue(Boolean.FALSE);
                        C1835450xkq.bl1(0, groupOperateResponse2);
                        c1835450xkq.Zk1(groupOperateResponse2);
                        return;
                    }
                }
                C1835450xkq c1835450xkq2 = this;
                if (groupOperateResponse2 == null) {
                    c1835450xkq2.i.setValue(Boolean.FALSE);
                    c1835450xkq2.f3804m.setValue(Boolean.TRUE);
                    C1835450xkq.al1(1, null);
                } else {
                    c1835450xkq2.i.setValue(Boolean.FALSE);
                    c1835450xkq2.Zk1(groupOperateResponse2);
                    C1835450xkq.bl1(1, groupOperateResponse2);
                }
            }
        }, new RequestControl("GroupOperateViewModel", controlType));
    }

    public final SpannableString Yk1(OperateInfo operateInfo) {
        int length;
        String strLJFF = operateInfo.LJFF();
        if (strLJFF == null) {
            return new SpannableString("");
        }
        ArrayList arrayList = new ArrayList();
        List<C1835480xkt> listLJI = operateInfo.LJI();
        if (listLJI != null) {
            for (C1835480xkt c1835480xkt : listLJI) {
                if (!TextUtils.isEmpty(c1835480xkt.LIZ()) && !TextUtils.isEmpty(c1835480xkt.LIZJ())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{{");
                    sb.append(c1835480xkt.LIZ());
                    sb.append("}}");
                    String strRelease = StringBuilderCache.release(sb);
                    arrayList.add(new Pair(Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) strLJFF, strRelease, 0, false, 6, (Object) null)), c1835480xkt));
                    String strLIZJ = c1835480xkt.LIZJ();
                    if (strLIZJ != null) {
                        strLJFF = StringsKt__StringsJVMKt.replaceFirst$default(strLJFF, strRelease, strLIZJ, false, 4, (Object) null);
                    }
                }
            }
        }
        SpannableString spannableString = new SpannableString(strLJFF);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final Pair pair = (Pair) it.next();
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0xkr
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.a, R.color.__res_0x7f0601f2));
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    String strLIZIZ;
                    List listSplit$default;
                    int role;
                    Member member;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (!this.a.c && (strLIZIZ = pair.getSecond().LIZIZ()) != null) {
                        C1835450xkq c1835450xkq = this.a;
                        String path = Uri.parse(strLIZIZ).getPath();
                        if (path != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() >= 3) {
                            String str = (String) listSplit$default.get(2);
                            if (str == null) {
                                str = "";
                            }
                            String strValueOf = String.valueOf(c1835450xkq.b);
                            String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(c1835450xkq.d);
                            Conversation conversation = c1835450xkq.d;
                            if (conversation != null && (member = conversation.getMember()) != null) {
                                role = member.getRole();
                            } else {
                                role = -1;
                            }
                            C1854550yFe.LJJLI("chat_setting", "", str, strValueOf, strLJJJLZIJ, C1854550yFe.LJJIJIIJIL(role));
                        }
                        C1726060uuP.LIZJ(strLIZIZ, "enter_person_detail", "smart_router");
                    }
                }
            };
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getFirst()).intValue();
            String strLIZJ2 = ((C1835480xkt) pair.getSecond()).LIZJ();
            if (strLIZJ2 != null) {
                length = strLIZJ2.length();
            } else {
                length = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, iIntValue, iIntValue2 + length, 17);
        }
        return spannableString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Zk1(GroupOperateResponse groupOperateResponse) {
        boolean zBooleanValue;
        long jLongValue;
        long jLongValue2;
        Boolean hasMore = groupOperateResponse.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f = zBooleanValue;
        Long nextCursor = groupOperateResponse.getNextCursor();
        if (nextCursor != null) {
            jLongValue = nextCursor.longValue();
        } else {
            jLongValue = 0;
        }
        this.e = jLongValue;
        ArrayList arrayList = new ArrayList();
        List<OperateInfo> listLJJLIIIJLJLI = groupOperateResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            for (OperateInfo operateInfo : listLJJLIIIJLJLI) {
                Long lLIZIZ = operateInfo.LIZIZ();
                if (lLIZIZ != null) {
                    jLongValue2 = lLIZIZ.longValue();
                } else {
                    jLongValue2 = 0;
                }
                String yearMonthDaySpaceStr = TimeUtils.getYearMonthDaySpaceStr(jLongValue2);
                yearMonthDaySpaceStr.toString();
                if (Intrinsics.areEqual(this.g, yearMonthDaySpaceStr)) {
                    operateInfo.LJIIJ = Yk1(operateInfo);
                    arrayList.add(operateInfo);
                } else {
                    OperateInfo operateInfo2 = new OperateInfo();
                    operateInfo2.LJIIIZ = 1;
                    operateInfo2.LJIIJ = new SpannableString(yearMonthDaySpaceStr);
                    arrayList.add(operateInfo2);
                    this.g = yearMonthDaySpaceStr;
                    operateInfo.LJIIJ = Yk1(operateInfo);
                    arrayList.add(operateInfo);
                }
            }
        }
        if (!this.f && (C1748690vUu.LIZIZ(arrayList) || C1748690vUu.LIZIZ(this.k.getValue()))) {
            OperateInfo operateInfo3 = new OperateInfo();
            operateInfo3.LJIIIZ = 2;
            arrayList.add(operateInfo3);
        }
        List list = (List) this.k.getValue();
        MutableLiveData<List<OperateInfo>> mutableLiveData = this.k;
        if (list != 0 && !list.isEmpty()) {
            list.addAll(arrayList);
            arrayList = list;
        }
        mutableLiveData.setValue(arrayList);
    }

    public static void al1(int i, Throwable th) {
        if (th == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshType: ");
            sb.append(i);
            sb.append(" LoadMoreFail: null");
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshType: ");
        sb2.append(i);
        sb2.append(" LoadMoreFail: ");
        sb2.append(th.getMessage());
        IMLog.LIZJ(StringBuilderCache.release(sb2));
    }

    public static void bl1(int i, GroupOperateResponse groupOperateResponse) {
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshType: ");
        sb.append(i);
        sb.append("operationInfoList.size: ");
        List<OperateInfo> listLJJLIIIJLJLI = groupOperateResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            size = listLJJLIIIJLJLI.size();
        } else {
            size = -1;
        }
        sb.append(size);
        sb.append("hasMore: ");
        Boolean hasMore = groupOperateResponse.getHasMore();
        Long l = null;
        if (hasMore == null) {
            hasMore = null;
        }
        sb.append(hasMore);
        sb.append("next_cursor: ");
        Long nextCursor = groupOperateResponse.getNextCursor();
        if (nextCursor != null) {
            l = nextCursor;
        }
        sb.append(l);
        IMLog.i(StringBuilderCache.release(sb));
    }
}
