package X;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.CompoundButton;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.AccountInfoItem;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832130Wds implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ C832120Wdr a;
    public final /* synthetic */ C832140Wdt b;

    public C832130Wds(C832120Wdr c832120Wdr, C832140Wdt c832140Wdt) {
        this.a = c832120Wdr;
        this.b = c832140Wdt;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.a.c, "oscar_sp_file", 0);
        View view = this.b.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        Object tag = view.getTag();
        if (tag != null) {
            AccountInfoItem accountInfoItem = (AccountInfoItem) tag;
            if (z) {
                sharedPreferences.edit().putString("account_id", accountInfoItem.getId()).apply();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("选择了账号：");
                sb.append(accountInfoItem.getName());
                C823920WDr.LIZ(StringBuilderCache.release(sb));
            } else {
                sharedPreferences.edit().remove("account_id").apply();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("放弃了账号：");
                sb2.append(accountInfoItem.getName());
                C823920WDr.LIZ(StringBuilderCache.release(sb2));
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AccountRecycleViewAdapter$onBindViewHolder$1_onCheckedChanged");
            transmitHandler.post(new Runnable() { // from class: X.0Wdu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.notifyDataSetChanged();
                }
            });
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.oscar.api.director.AccountInfoItem");
    }
}
