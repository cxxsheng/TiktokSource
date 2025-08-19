package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.picker.preload.PickerNitaPreloader;
import com.ss.android.ugc.aweme.im.picker.preload.PickerPreloadManager;
import com.ss.android.ugc.aweme.im.picker.rips.container.FullPickerFragment;
import com.ss.android.ugc.aweme.im.picker.rips.container.HalfPickerFragment;
import com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MRH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MRH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, C1841180xu5 params) {
        FragmentActivity fragmentActivity;
        PickerFragment fullPickerFragment;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        List<AbstractC1123630fEk> list = params.LIZ.LIZ;
        int i = 0;
        if (list != null && !list.isEmpty()) {
            Context context2 = null;
            ContactSelectPanelMonitor.LJ(null, ContactSelectPanelMonitor.PANEL.RipsPickerFragment);
            Context baseContext = context;
            while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof FragmentActivity)) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            }
            if ((baseContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) baseContext) != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (supportFragmentManager.isDestroyed()) {
                    IMModuleTag iMModuleTag = IMModuleTag.PICKER;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start failed, cause: activity:");
                    sb.append(fragmentActivity);
                    sb.append(", isStateSaved:");
                    sb.append(supportFragmentManager.isStateSaved());
                    sb.append(", isDestroyed:");
                    sb.append(supportFragmentManager.isDestroyed());
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    return;
                }
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                if (params.LIZJ.LIZLLL != null) {
                    fullPickerFragment = new HalfPickerFragment();
                } else {
                    fullPickerFragment = new FullPickerFragment();
                }
                fullPickerFragment.e = params;
                fragmentTransactionBeginTransaction.add(fullPickerFragment, fullPickerFragment.CV());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                Lazy lazy = PickerPreloadManager.LIZ;
                int iLIZ = C3304019v.LIZ(params.LJIIIIZZ.LIZIZ.LJIIIIZZ());
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(Integer.valueOf(iLIZ));
                    i++;
                } while (i < 10);
                PickerNitaPreloader pickerNitaPreloader = (PickerNitaPreloader) PickerPreloadManager.LIZ.getValue();
                PickerNitaPreloader.PreloadTag loadTag = PickerNitaPreloader.PreloadTag.VIEW_HOLDER;
                pickerNitaPreloader.getClass();
                Intrinsics.checkNotNullParameter(loadTag, "loadTag");
                pickerNitaPreloader.LIZ = new WeakReference<>(context);
                IMModuleTag iMModuleTag2 = IMModuleTag.PICKER;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preload context ");
                sb2.append(context);
                sb2.append(" layouts.size = ");
                sb2.append(arrayList.size());
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                Nita nita = Nita.INSTANCE;
                final String tag = loadTag.getTag();
                final int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                final NitaViewFactory nitaViewFactory = (NitaViewFactory) pickerNitaPreloader.LIZIZ.getValue();
                nita.addNitaView(new AbsGlobalNitaView(tag, intArray, nitaViewFactory) { // from class: X.0aKG
                    public final String a;
                    public final int[] b;
                    public final NitaViewFactory c;

                    @Override // com.bytedance.nita.api.INitaView
                    public final int theme() {
                        return 0;
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final int[] layoutResIds() {
                        return this.b;
                    }

                    @Override // com.bytedance.nita.api.INitaView
                    public final NitaSchdulerType schdulerType() {
                        return NitaSchdulerType.AT_ONCE;
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final NitaViewFactory viewFactory() {
                        NitaViewFactory nitaViewFactory2 = this.c;
                        if (nitaViewFactory2 != null) {
                            return nitaViewFactory2;
                        }
                        return super.viewFactory();
                    }

                    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                    public final String viewTag() {
                        String str = this.a;
                        if (str != null) {
                            return str;
                        }
                        return super.viewTag();
                    }

                    {
                        Intrinsics.checkNotNullParameter(intArray, "layouts");
                        this.a = tag;
                        this.b = intArray;
                        this.c = nitaViewFactory;
                    }
                });
                String tag2 = loadTag.getTag();
                WeakReference<Context> weakReference = pickerNitaPreloader.LIZ;
                if (weakReference != null) {
                    context2 = weakReference.get();
                }
                nita.preCreateView(tag2, 1, context2);
                return;
            }
            return;
        }
        IMLog2.LIZJ(IMModuleTag.PICKER, "start failed, cause: pages is null or empty");
    }
}
