package X;

import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.bullet.module.base.ui.OperationButton;
import com.ss.android.ugc.aweme.commercialize.views.OpenURLHintLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1549300qJJ extends AbstractC1549270qJG {
    @Override // X.AbstractC1549270qJG
    public final void LJIILLIIL(C1548470qHy commonBizWebParams) throws Resources.NotFoundException {
        C1549160qJ5 c1549160qJ5;
        C1553510qQ6 c1553510qQ6;
        Intrinsics.checkNotNullParameter(commonBizWebParams, "commonBizWebParams");
        boolean zBooleanValue = false;
        if (Intrinsics.areEqual(commonBizWebParams.LJJ.getValue(), Boolean.TRUE) && (c1553510qQ6 = this.x) != null && !StringUtils.isEmpty("copylink")) {
            OperationButton[] operationButtonArrValues = OperationButton.values();
            int length = operationButtonArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                OperationButton operationButton = operationButtonArrValues[i];
                if (TextUtils.equals("copylink", operationButton.key)) {
                    int i2 = operationButton.id;
                    if (i2 > 0) {
                        UIUtils.setViewVisibility(c1553510qQ6.LJFF.findViewById(i2), 8);
                        if (c1553510qQ6.LJ == null) {
                            c1553510qQ6.LJ = new ArrayList();
                        }
                        if (!((ArrayList) c1553510qQ6.LJ).contains(Integer.valueOf(i2))) {
                            ((ArrayList) c1553510qQ6.LJ).add(Integer.valueOf(i2));
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        BooleanParam booleanParam = null;
        if ((commonBizWebParams instanceof C1549160qJ5) && (c1549160qJ5 = (C1549160qJ5) commonBizWebParams) != null) {
            BooleanParam booleanParam2 = c1549160qJ5.LJLJJLL;
            if (booleanParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("forbiddenShowOpenHint");
            } else {
                booleanParam = booleanParam2;
            }
            Boolean value = booleanParam.getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            }
        }
        OpenURLHintLayout openURLHintLayout = this.j;
        if (openURLHintLayout != null) {
            openURLHintLayout.LIZJ(AwemeService.LJIJI().LJI(commonBizWebParams.LIZIZ()), zBooleanValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1549300qJJ(ContextProviderFactory providerFactory, C1549090qIy bulletBusiness) {
        super(providerFactory, bulletBusiness);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
    }
}
