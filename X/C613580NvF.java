package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0NvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613580NvF extends BaseSlcContentViewManager<ECTagListView> {
    public String H4;
    public ViewOnLayoutChangeListenerC613600NvH I4;
    public float J4;
    public Map<String, ? extends Object> K4;

    public final InterfaceC613620NvJ LJIILLIIL() {
        SlcTemplateContext templateContext = getTemplateContext();
        String uniqueNodeId = getTemplateContext().getUniqueNodeId();
        if (uniqueNodeId == null) {
            uniqueNodeId = "";
        }
        Object templateService = templateContext.getTemplateService(uniqueNodeId);
        if (templateService instanceof InterfaceC613620NvJ) {
            return (InterfaceC613620NvJ) templateService;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C613580NvF(SlcTemplateContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.H4 = "";
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
    public final View onCreateContentView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ECTagListView(context, null, 6);
    }

    public final void LJIIZILJ(Map<String, ? extends Object> map) {
        Float fLJ;
        Object obj = map.get("color_animation_percent");
        if (obj != null && (fLJ = C0DZ4.LJ(obj)) != null && !Intrinsics.areEqual(fLJ, this.J4)) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ShopTagListViewManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateColorPercent: ");
            sb.append(fLJ);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            this.J4 = fLJ.floatValue();
            ECTagListView contentView = getContentView();
            if (contentView != null) {
                contentView.LJII(this.J4);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0NvH] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        C613590NvG c613590NvGLIZJ;
        String str;
        Integer num;
        Map<String, String> map;
        Function0<String> function0;
        Object objCreateFailure;
        C613590NvG c613590NvGLIZJ2;
        String str2;
        Integer num2;
        Map<String, String> map2;
        Function0<String> function02;
        Object value;
        Intrinsics.checkNotNullParameter(props, "props");
        if (getContentView() == null) {
            return;
        }
        ECShopABSettings.LIZ.getClass();
        C605700NiX c605700NiX = null;
        if (ECShopABSettings.LJIIL() != 1 && ECShopABSettings.LJIIL() != 100) {
            String jSONString = this.H4;
            for (Map.Entry<String, ? extends Object> entry : props.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), "tag_list") && ((value = entry.getValue()) == null || (jSONString = ECHybridGsonUtilKt.toJSONString(value)) == null)) {
                    jSONString = "";
                }
            }
            if (jSONString.length() > 0 && !Intrinsics.areEqual(jSONString, this.H4)) {
                ECLogService.INSTANCE.tag("ShopTagListViewManager").d("update taglist data and bind");
                this.H4 = jSONString;
                try {
                    objCreateFailure = (ECTagListDTO) GsonUtil.fromJson(jSONString, ECTagListDTO.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.slicecard.viewmanager.ShopTagListViewManager", "onUpdateProp", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                ECTagListDTO eCTagListDTO = (ECTagListDTO) objCreateFailure;
                if (eCTagListDTO != null) {
                    InterfaceC613620NvJ interfaceC613620NvJLJIILLIIL = LJIILLIIL();
                    if (interfaceC613620NvJLJIILLIIL != null) {
                        c613590NvGLIZJ2 = interfaceC613620NvJLJIILLIIL.LIZJ(eCTagListDTO, getContentView());
                    } else {
                        c613590NvGLIZJ2 = null;
                    }
                    ECTagListView contentView = getContentView();
                    if (contentView != null) {
                        if (c613590NvGLIZJ2 != null) {
                            str2 = c613590NvGLIZJ2.LIZ;
                        } else {
                            str2 = null;
                        }
                        eCTagListDTO.setScene(str2);
                        if (c613590NvGLIZJ2 != null) {
                            num2 = c613590NvGLIZJ2.LIZIZ;
                            map2 = c613590NvGLIZJ2.LIZJ;
                            function02 = c613590NvGLIZJ2.LIZLLL;
                            c605700NiX = c613590NvGLIZJ2.LJ;
                        } else {
                            num2 = null;
                            map2 = null;
                            function02 = null;
                        }
                        contentView.LIZ(eCTagListDTO, num2, map2, function02, c605700NiX, null);
                    }
                    InterfaceC613620NvJ interfaceC613620NvJLJIILLIIL2 = LJIILLIIL();
                    if (interfaceC613620NvJLJIILLIIL2 != null) {
                        interfaceC613620NvJLJIILLIIL2.LIZIZ(getContentView(), eCTagListDTO);
                    }
                }
                ECTagListView contentView2 = getContentView();
                if (contentView2 != null) {
                    contentView2.LJII(this.J4);
                }
                this.I4 = new View.OnLayoutChangeListener() { // from class: X.0NvH
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        ECTagListView contentView3 = this.a.getContentView();
                        if (contentView3 != null) {
                            contentView3.removeOnLayoutChangeListener(this.a.I4);
                        }
                        InterfaceC613620NvJ interfaceC613620NvJLJIILLIIL3 = this.a.LJIILLIIL();
                        if (interfaceC613620NvJLJIILLIIL3 != null) {
                            interfaceC613620NvJLJIILLIIL3.LIZLLL(this.a.getContentView());
                        }
                    }
                };
                ECTagListView contentView3 = getContentView();
                if (contentView3 != null) {
                    contentView3.addOnLayoutChangeListener(this.I4);
                }
            }
            LJIIZILJ(props);
            return;
        }
        Map<String, ? extends Object> map3 = null;
        for (Map.Entry<String, ? extends Object> entry2 : props.entrySet()) {
            if (Intrinsics.areEqual(entry2.getKey(), "tag_list")) {
                Object value2 = entry2.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                map3 = (Map) value2;
            }
        }
        if (!Intrinsics.areEqual(map3, this.K4)) {
            this.K4 = map3;
            ECTagListDTO eCTagListDTO2 = new ECTagListDTO(map3);
            InterfaceC613620NvJ interfaceC613620NvJLJIILLIIL3 = LJIILLIIL();
            if (interfaceC613620NvJLJIILLIIL3 != null) {
                c613590NvGLIZJ = interfaceC613620NvJLJIILLIIL3.LIZJ(eCTagListDTO2, getContentView());
            } else {
                c613590NvGLIZJ = null;
            }
            ECTagListView contentView4 = getContentView();
            if (contentView4 != null) {
                if (c613590NvGLIZJ != null) {
                    str = c613590NvGLIZJ.LIZ;
                } else {
                    str = null;
                }
                eCTagListDTO2.setScene(str);
                if (c613590NvGLIZJ != null) {
                    num = c613590NvGLIZJ.LIZIZ;
                    map = c613590NvGLIZJ.LIZJ;
                    function0 = c613590NvGLIZJ.LIZLLL;
                    c605700NiX = c613590NvGLIZJ.LJ;
                } else {
                    num = null;
                    map = null;
                    function0 = null;
                }
                contentView4.LIZ(eCTagListDTO2, num, map, function0, c605700NiX, null);
            }
            InterfaceC613620NvJ interfaceC613620NvJLJIILLIIL4 = LJIILLIIL();
            if (interfaceC613620NvJLJIILLIIL4 != null) {
                interfaceC613620NvJLJIILLIIL4.LIZIZ(getContentView(), eCTagListDTO2);
            }
            ECTagListView contentView5 = getContentView();
            if (contentView5 != null) {
                contentView5.LJII(this.J4);
            }
            ECTagListView contentView6 = getContentView();
            if (contentView6 != null) {
                TimonTransmit.android_view_View_post(contentView6, new Runnable() { // from class: X.0NvI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC613620NvJ interfaceC613620NvJLJIILLIIL5 = this.a.LJIILLIIL();
                        if (interfaceC613620NvJLJIILLIIL5 != null) {
                            interfaceC613620NvJLJIILLIIL5.LIZLLL(this.a.getContentView());
                        }
                    }
                });
            }
        }
        LJIIZILJ(props);
    }
}
