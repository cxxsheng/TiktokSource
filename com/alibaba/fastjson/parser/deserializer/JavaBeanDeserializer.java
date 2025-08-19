package com.alibaba.fastjson.parser.deserializer;

import com.GlobalProxyLancet;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes49.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    public final Map<String, FieldDeserializer> alterNameFieldDeserializers;
    public final JavaBeanInfo beanInfo;
    public final Class<?> clazz;
    public ConcurrentMap<String, Object> extraFieldDeserializers;
    public Map<String, FieldDeserializer> fieldDeserializerMap;
    public final FieldDeserializer[] fieldDeserializers;
    public transient long[] hashArray;
    public transient short[] hashArrayMapping;
    public transient long[] smartMatchHashArray;
    public transient short[] smartMatchHashArrayMapping;
    public final FieldDeserializer[] sortedFieldDeserializers;

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:353:0x0522, code lost:
    
        if (r0 == (-2)) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x060b, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0616, code lost:
    
        if (r9 != null) goto L559;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0618, code lost:
    
        if (r8 != null) goto L418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x061a, code lost:
    
        r9 = (T) createInstance(r37, r38);
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x061e, code lost:
    
        if (r5 != null) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0620, code lost:
    
        r5 = r37.setContext(r7, r9, r39);
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0624, code lost:
    
        if (r5 == null) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x0626, code lost:
    
        r5.object = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0628, code lost:
    
        r37.setContext(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x062b, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x062c, code lost:
    
        r0 = r36.beanInfo;
        r14 = r0.creatorConstructorParameters;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x0632, code lost:
    
        if (r14 == null) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0634, code lost:
    
        r6 = new java.lang.Object[r14.length];
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0639, code lost:
    
        if (r11 >= r14.length) goto L630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x063b, code lost:
    
        r10 = r8.remove(r14[r11]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0641, code lost:
    
        if (r10 != null) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0643, code lost:
    
        r1 = r36.beanInfo;
        r2 = r1.creatorConstructorParameterTypes[r11];
        r1 = r1.fields[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x064f, code lost:
    
        if (r2 != java.lang.Byte.TYPE) goto L430;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0651, code lost:
    
        r10 = java.lang.Byte.valueOf((byte) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0655, code lost:
    
        r6[r11] = r10;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x065c, code lost:
    
        if (r2 != java.lang.Short.TYPE) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x065e, code lost:
    
        r10 = java.lang.Short.valueOf((short) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0665, code lost:
    
        if (r2 != java.lang.Integer.TYPE) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0667, code lost:
    
        r10 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x066e, code lost:
    
        if (r2 != java.lang.Long.TYPE) goto L439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0670, code lost:
    
        r10 = 0L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0677, code lost:
    
        if (r2 != java.lang.Float.TYPE) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0679, code lost:
    
        r10 = java.lang.Float.valueOf(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x0680, code lost:
    
        if (r2 != java.lang.Double.TYPE) goto L445;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x0682, code lost:
    
        r10 = java.lang.Double.valueOf(0.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0689, code lost:
    
        if (r2 != java.lang.Boolean.TYPE) goto L448;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x068b, code lost:
    
        r10 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0690, code lost:
    
        if (r2 != java.lang.String.class) goto L638;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0699, code lost:
    
        if ((r1.parserFeatures & com.alibaba.fastjson.parser.Feature.InitStringFieldAsEmpty.mask) == 0) goto L639;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x069b, code lost:
    
        r10 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x069e, code lost:
    
        r1 = r36.beanInfo.creatorConstructorParameterTypes;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x06a2, code lost:
    
        if (r1 == null) goto L641;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x06a5, code lost:
    
        if (r11 >= r1.length) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x06a7, code lost:
    
        r4 = r1[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x06ab, code lost:
    
        if ((r4 instanceof java.lang.Class) == false) goto L643;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x06ad, code lost:
    
        r4 = (java.lang.Class) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x06b3, code lost:
    
        if (r4.isInstance(r10) != false) goto L644;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x06b7, code lost:
    
        if ((r10 instanceof java.util.List) == false) goto L645;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x06b9, code lost:
    
        r2 = (java.util.List) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x06c1, code lost:
    
        if (r2.size() != 1) goto L646;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x06cb, code lost:
    
        if (r4.isInstance(r2.get(r3)) == false) goto L647;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x06cd, code lost:
    
        r10 = r2.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x06d2, code lost:
    
        r11 = r0.fields;
        r10 = r11.length;
        r6 = new java.lang.Object[r10];
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x06d8, code lost:
    
        if (r4 >= r10) goto L664;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x06da, code lost:
    
        r2 = r11[r4];
        r15 = r8.get(r2.name);
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x06e2, code lost:
    
        if (r15 != null) goto L475;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x06e4, code lost:
    
        r1 = r2.fieldType;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x06e8, code lost:
    
        if (r1 != java.lang.Byte.TYPE) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x06ea, code lost:
    
        r15 = java.lang.Byte.valueOf((byte) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x06ee, code lost:
    
        r6[r4] = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x06f3, code lost:
    
        if (r1 != java.lang.Short.TYPE) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x06f5, code lost:
    
        r15 = java.lang.Short.valueOf((short) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x06fc, code lost:
    
        if (r1 != java.lang.Integer.TYPE) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x06fe, code lost:
    
        r15 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0705, code lost:
    
        if (r1 != java.lang.Long.TYPE) goto L485;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x0707, code lost:
    
        r15 = 0L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x070e, code lost:
    
        if (r1 != java.lang.Float.TYPE) goto L488;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0710, code lost:
    
        r15 = java.lang.Float.valueOf(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0717, code lost:
    
        if (r1 != java.lang.Double.TYPE) goto L491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0719, code lost:
    
        r15 = java.lang.Double.valueOf(0.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0720, code lost:
    
        if (r1 != java.lang.Boolean.TYPE) goto L494;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0722, code lost:
    
        r15 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0727, code lost:
    
        if (r1 != java.lang.String.class) goto L475;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0730, code lost:
    
        if ((r2.parserFeatures & com.alibaba.fastjson.parser.Feature.InitStringFieldAsEmpty.mask) == 0) goto L475;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0732, code lost:
    
        r15 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x0735, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0738, code lost:
    
        r1 = r36.beanInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x073c, code lost:
    
        if (r1.creatorConstructor == null) goto L547;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0740, code lost:
    
        if (r1.f5133kotlin == false) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x0742, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0744, code lost:
    
        if (r2 >= r6.length) goto L650;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x0748, code lost:
    
        if (r6[r2] != null) goto L651;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x074a, code lost:
    
        r1 = r36.beanInfo.fields;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x074e, code lost:
    
        if (r1 == null) goto L652;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x0751, code lost:
    
        if (r2 >= r1.length) goto L653;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x075a, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x075d, code lost:
    
        if (r1[r2].fieldClass != java.lang.String.class) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x075f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0761, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0762, code lost:
    
        if (r0 == false) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0764, code lost:
    
        r1 = r36.beanInfo.kotlinDefaultConstructor;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0768, code lost:
    
        if (r1 == null) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x076a, code lost:
    
        r9 = (T) r1.newInstance(new java.lang.Object[r3]);
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x0772, code lost:
    
        if (r4 >= r6.length) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x0774, code lost:
    
        r2 = r6[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x0776, code lost:
    
        if (r2 == null) goto L661;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x0778, code lost:
    
        r1 = r36.beanInfo.fields;
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x077c, code lost:
    
        if (r1 == null) goto L662;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x077f, code lost:
    
        if (r4 >= r1.length) goto L663;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x0781, code lost:
    
        r1[r4].set(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x0786, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0789, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x078c, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x078e, code lost:
    
        r9 = (T) r36.beanInfo.creatorConstructor.newInstance(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0796, code lost:
    
        if (r14 == null) goto L554;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x0798, code lost:
    
        r4 = r8.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x07a4, code lost:
    
        if (r4.hasNext() == false) goto L654;
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x07a6, code lost:
    
        r2 = (java.util.Map.Entry) r4.next();
        r1 = getFieldDeserializer((java.lang.String) r2.getKey());
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x07b6, code lost:
    
        if (r1 == null) goto L657;
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x07b8, code lost:
    
        r1.setValue(r9, r2.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x07c0, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x07e7, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create instance error, " + r14 + ", " + r36.beanInfo.creatorConstructor.toGenericString(), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x07e8, code lost:
    
        r1 = r1.factoryMethod;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x07ea, code lost:
    
        if (r1 == null) goto L554;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x07ed, code lost:
    
        r9 = (T) com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, null, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:551:0x07f2, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x0811, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create factory method error, " + r36.beanInfo.factoryMethod.toString(), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x0812, code lost:
    
        if (r5 == null) goto L559;
     */
    /* JADX WARN: Code restructure failed: missing block: B:556:0x0815, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x0816, code lost:
    
        r8 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x0818, code lost:
    
        r5.object = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x081a, code lost:
    
        r1 = r36.beanInfo.buildMethod;
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x081e, code lost:
    
        if (r1 != null) goto L597;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x0820, code lost:
    
        if (r5 == null) goto L563;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0822, code lost:
    
        r5.object = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x0824, code lost:
    
        r37.setContext(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0827, code lost:
    
        return (T) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x0828, code lost:
    
        r0 = (T) com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r9, new java.lang.Object[r3]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x082e, code lost:
    
        if (r5 == null) goto L568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0830, code lost:
    
        r5.object = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0832, code lost:
    
        r37.setContext(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x0835, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x0836, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x083e, code lost:
    
        throw new com.alibaba.fastjson.JSONException("build object error", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x0862, code lost:
    
        r8 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0395 A[Catch: all -> 0x0861, TryCatch #0 {all -> 0x0861, blocks: (B:100:0x017b, B:104:0x0184, B:106:0x0192, B:108:0x0196, B:113:0x01ad, B:115:0x01b1, B:260:0x0395, B:262:0x039f, B:264:0x03a8, B:413:0x0620, B:538:0x0798, B:539:0x07a0, B:541:0x07a6, B:543:0x07b8, B:558:0x0818, B:559:0x081a, B:565:0x0828, B:571:0x0837, B:572:0x083e, B:267:0x03b6, B:356:0x052c, B:358:0x0538, B:360:0x0544, B:361:0x0546, B:363:0x0553, B:397:0x05e1, B:398:0x05e8, B:364:0x055e, B:366:0x0566, B:368:0x056c, B:369:0x0578, B:372:0x0581, B:375:0x0587, B:377:0x058b, B:379:0x0599, B:381:0x05a1, B:382:0x05a7, B:384:0x05ad, B:386:0x05b3, B:387:0x05b9, B:388:0x05bf, B:389:0x05c3, B:392:0x05cc, B:399:0x05e9, B:400:0x0602, B:275:0x03cd, B:279:0x03d7, B:281:0x03e3, B:283:0x03f8, B:285:0x0400, B:287:0x040a, B:288:0x0420, B:290:0x0428, B:292:0x042c, B:294:0x0437, B:296:0x043f, B:406:0x060d, B:407:0x0614, B:277:0x03d3, B:300:0x0449, B:302:0x044f, B:303:0x0457, B:305:0x045d, B:118:0x01bb, B:122:0x01ca, B:128:0x01df, B:133:0x01f4, B:135:0x01f8, B:141:0x020f, B:147:0x0226, B:151:0x0236, B:155:0x0242, B:159:0x024e, B:163:0x025a, B:165:0x0260, B:168:0x0270, B:170:0x0278, B:172:0x027c, B:179:0x0298, B:186:0x02af, B:193:0x02c6, B:198:0x02d7, B:201:0x02e1, B:203:0x02eb, B:207:0x02f8, B:206:0x02f4, B:212:0x0303, B:214:0x030d, B:218:0x031a, B:217:0x0316, B:223:0x0325, B:227:0x0338, B:226:0x0334, B:232:0x0343, B:234:0x034d, B:238:0x035a, B:237:0x0356, B:243:0x0365, B:245:0x036d, B:249:0x037a, B:248:0x0376), top: B:590:0x017b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0447 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x044f A[Catch: all -> 0x0861, TryCatch #0 {all -> 0x0861, blocks: (B:100:0x017b, B:104:0x0184, B:106:0x0192, B:108:0x0196, B:113:0x01ad, B:115:0x01b1, B:260:0x0395, B:262:0x039f, B:264:0x03a8, B:413:0x0620, B:538:0x0798, B:539:0x07a0, B:541:0x07a6, B:543:0x07b8, B:558:0x0818, B:559:0x081a, B:565:0x0828, B:571:0x0837, B:572:0x083e, B:267:0x03b6, B:356:0x052c, B:358:0x0538, B:360:0x0544, B:361:0x0546, B:363:0x0553, B:397:0x05e1, B:398:0x05e8, B:364:0x055e, B:366:0x0566, B:368:0x056c, B:369:0x0578, B:372:0x0581, B:375:0x0587, B:377:0x058b, B:379:0x0599, B:381:0x05a1, B:382:0x05a7, B:384:0x05ad, B:386:0x05b3, B:387:0x05b9, B:388:0x05bf, B:389:0x05c3, B:392:0x05cc, B:399:0x05e9, B:400:0x0602, B:275:0x03cd, B:279:0x03d7, B:281:0x03e3, B:283:0x03f8, B:285:0x0400, B:287:0x040a, B:288:0x0420, B:290:0x0428, B:292:0x042c, B:294:0x0437, B:296:0x043f, B:406:0x060d, B:407:0x0614, B:277:0x03d3, B:300:0x0449, B:302:0x044f, B:303:0x0457, B:305:0x045d, B:118:0x01bb, B:122:0x01ca, B:128:0x01df, B:133:0x01f4, B:135:0x01f8, B:141:0x020f, B:147:0x0226, B:151:0x0236, B:155:0x0242, B:159:0x024e, B:163:0x025a, B:165:0x0260, B:168:0x0270, B:170:0x0278, B:172:0x027c, B:179:0x0298, B:186:0x02af, B:193:0x02c6, B:198:0x02d7, B:201:0x02e1, B:203:0x02eb, B:207:0x02f8, B:206:0x02f4, B:212:0x0303, B:214:0x030d, B:218:0x031a, B:217:0x0316, B:223:0x0325, B:227:0x0338, B:226:0x0334, B:232:0x0343, B:234:0x034d, B:238:0x035a, B:237:0x0356, B:243:0x0365, B:245:0x036d, B:249:0x037a, B:248:0x0376), top: B:590:0x017b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x045d A[Catch: all -> 0x0861, TryCatch #0 {all -> 0x0861, blocks: (B:100:0x017b, B:104:0x0184, B:106:0x0192, B:108:0x0196, B:113:0x01ad, B:115:0x01b1, B:260:0x0395, B:262:0x039f, B:264:0x03a8, B:413:0x0620, B:538:0x0798, B:539:0x07a0, B:541:0x07a6, B:543:0x07b8, B:558:0x0818, B:559:0x081a, B:565:0x0828, B:571:0x0837, B:572:0x083e, B:267:0x03b6, B:356:0x052c, B:358:0x0538, B:360:0x0544, B:361:0x0546, B:363:0x0553, B:397:0x05e1, B:398:0x05e8, B:364:0x055e, B:366:0x0566, B:368:0x056c, B:369:0x0578, B:372:0x0581, B:375:0x0587, B:377:0x058b, B:379:0x0599, B:381:0x05a1, B:382:0x05a7, B:384:0x05ad, B:386:0x05b3, B:387:0x05b9, B:388:0x05bf, B:389:0x05c3, B:392:0x05cc, B:399:0x05e9, B:400:0x0602, B:275:0x03cd, B:279:0x03d7, B:281:0x03e3, B:283:0x03f8, B:285:0x0400, B:287:0x040a, B:288:0x0420, B:290:0x0428, B:292:0x042c, B:294:0x0437, B:296:0x043f, B:406:0x060d, B:407:0x0614, B:277:0x03d3, B:300:0x0449, B:302:0x044f, B:303:0x0457, B:305:0x045d, B:118:0x01bb, B:122:0x01ca, B:128:0x01df, B:133:0x01f4, B:135:0x01f8, B:141:0x020f, B:147:0x0226, B:151:0x0236, B:155:0x0242, B:159:0x024e, B:163:0x025a, B:165:0x0260, B:168:0x0270, B:170:0x0278, B:172:0x027c, B:179:0x0298, B:186:0x02af, B:193:0x02c6, B:198:0x02d7, B:201:0x02e1, B:203:0x02eb, B:207:0x02f8, B:206:0x02f4, B:212:0x0303, B:214:0x030d, B:218:0x031a, B:217:0x0316, B:223:0x0325, B:227:0x0338, B:226:0x0334, B:232:0x0343, B:234:0x034d, B:238:0x035a, B:237:0x0356, B:243:0x0365, B:245:0x036d, B:249:0x037a, B:248:0x0376), top: B:590:0x017b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0505 A[Catch: all -> 0x085e, TryCatch #12 {all -> 0x085e, blocks: (B:355:0x0526, B:343:0x04fd, B:345:0x0505, B:347:0x050b, B:348:0x0512, B:350:0x051a, B:573:0x083f, B:574:0x085d, B:334:0x04d0, B:336:0x04e2, B:338:0x04e8, B:339:0x04ed, B:341:0x04f5, B:342:0x04fc, B:354:0x0524), top: B:606:0x04fd }] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0597 A[PHI: r0
      0x0597: PHI (r0v171 java.lang.Object) = (r0v168 java.lang.Object), (r0v172 java.lang.Object) binds: [B:376:0x0589, B:367:0x056a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:584:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0526 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T deserialze(com.alibaba.fastjson.parser.DefaultJSONParser r37, java.lang.reflect.Type r38, java.lang.Object r39, java.lang.Object r40, int r41, int[] r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.deserialze(com.alibaba.fastjson.parser.DefaultJSONParser, java.lang.reflect.Type, java.lang.Object, java.lang.Object, int, int[]):java.lang.Object");
    }

    public FieldDeserializer getFieldDeserializer(String str) {
        return getFieldDeserializer(str, null);
    }

    public FieldDeserializer smartMatch(String str) {
        return smartMatch(str, null);
    }

    public Type getFieldType(int i) {
        return this.sortedFieldDeserializers[i].fieldInfo.fieldType;
    }

    public FieldDeserializer getFieldDeserializer(long j) {
        int i = 0;
        if (this.hashArray == null) {
            long[] jArr = new long[this.sortedFieldDeserializers.length];
            int i2 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i2 >= fieldDeserializerArr.length) {
                    break;
                }
                jArr[i2] = TypeUtils.fnv1a_64(fieldDeserializerArr[i2].fieldInfo.name);
                i2++;
            }
            Arrays.sort(jArr);
            this.hashArray = jArr;
        }
        int iBinarySearch = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            while (true) {
                FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i >= fieldDeserializerArr2.length) {
                    break;
                }
                int iBinarySearch2 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(fieldDeserializerArr2[i].fieldInfo.name));
                if (iBinarySearch2 >= 0) {
                    sArr[iBinarySearch2] = (short) i;
                }
                i++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch];
        if (s == -1) {
            return null;
        }
        return this.sortedFieldDeserializers[s];
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls) {
        this(parserConfig, cls, cls);
    }

    private Object createFactoryInstance(ParserConfig parserConfig, Object obj) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.beanInfo.factoryMethod, null, new Object[]{obj});
    }

    public void check(JSONLexer jSONLexer, int i) {
        if (jSONLexer.token() == i) {
        } else {
            throw new JSONException("syntax error");
        }
    }

    public static boolean isSetFlag(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        int i2 = i / 32;
        int i3 = i % 32;
        if (i2 < iArr.length) {
            if (((1 << i3) & iArr[i2]) != 0) {
                return true;
            }
        }
        return false;
    }

    public Enum<?> scanEnum(JSONLexer jSONLexer, char c) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("illegal enum. ");
        sb.append(jSONLexer.info());
        throw new JSONException(StringBuilderCache.release(sb));
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) {
        this.clazz = javaBeanInfo.clazz;
        this.beanInfo = javaBeanInfo;
        FieldInfo[] fieldInfoArr = javaBeanInfo.sortedFields;
        this.sortedFieldDeserializers = new FieldDeserializer[fieldInfoArr.length];
        int length = fieldInfoArr.length;
        HashMap map = null;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo = javaBeanInfo.sortedFields[i];
            FieldDeserializer fieldDeserializerCreateFieldDeserializer = parserConfig.createFieldDeserializer(parserConfig, javaBeanInfo, fieldInfo);
            this.sortedFieldDeserializers[i] = fieldDeserializerCreateFieldDeserializer;
            if (length > 128) {
                if (this.fieldDeserializerMap == null) {
                    this.fieldDeserializerMap = new HashMap();
                }
                this.fieldDeserializerMap.put(fieldInfo.name, fieldDeserializerCreateFieldDeserializer);
            }
            for (String str : fieldInfo.alternateNames) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, fieldDeserializerCreateFieldDeserializer);
            }
        }
        this.alterNameFieldDeserializers = map;
        FieldInfo[] fieldInfoArr2 = javaBeanInfo.fields;
        this.fieldDeserializers = new FieldDeserializer[fieldInfoArr2.length];
        int length2 = fieldInfoArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.fieldDeserializers[i2] = getFieldDeserializer(javaBeanInfo.fields[i2].name);
        }
    }

    public FieldDeserializer getFieldDeserializer(String str, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        if (str == null) {
            return null;
        }
        Map<String, FieldDeserializer> map = this.fieldDeserializerMap;
        if (map != null && (fieldDeserializer = map.get(str)) != null) {
            return fieldDeserializer;
        }
        int length = this.sortedFieldDeserializers.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedFieldDeserializers[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else if (iCompareTo > 0) {
                length = i2 - 1;
            } else {
                if (isSetFlag(i2, iArr)) {
                    return null;
                }
                return this.sortedFieldDeserializers[i2];
            }
        }
        Map<String, FieldDeserializer> map2 = this.alterNameFieldDeserializers;
        if (map2 == null) {
            return null;
        }
        return map2.get(str);
    }

    public FieldDeserializer smartMatch(String str, int[] iArr) {
        boolean zStartsWith;
        if (str == null) {
            return null;
        }
        FieldDeserializer fieldDeserializer = getFieldDeserializer(str, iArr);
        if (fieldDeserializer == null) {
            long jFnv1a_64_lower = TypeUtils.fnv1a_64_lower(str);
            int i = 0;
            if (this.smartMatchHashArray == null) {
                long[] jArr = new long[this.sortedFieldDeserializers.length];
                int i2 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i2 >= fieldDeserializerArr.length) {
                        break;
                    }
                    jArr[i2] = TypeUtils.fnv1a_64_lower(fieldDeserializerArr[i2].fieldInfo.name);
                    i2++;
                }
                Arrays.sort(jArr);
                this.smartMatchHashArray = jArr;
            }
            int iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, jFnv1a_64_lower);
            if (iBinarySearch < 0) {
                zStartsWith = str.startsWith("is");
                if (zStartsWith) {
                    iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_lower(str.substring(2)));
                    if (iBinarySearch >= 0) {
                    }
                }
            } else {
                zStartsWith = false;
            }
            if (this.smartMatchHashArrayMapping == null) {
                short[] sArr = new short[this.smartMatchHashArray.length];
                Arrays.fill(sArr, (short) -1);
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                    if (i >= fieldDeserializerArr2.length) {
                        break;
                    }
                    int iBinarySearch2 = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_lower(fieldDeserializerArr2[i].fieldInfo.name));
                    if (iBinarySearch2 >= 0) {
                        sArr[iBinarySearch2] = (short) i;
                    }
                    i++;
                }
                this.smartMatchHashArrayMapping = sArr;
            }
            short s = this.smartMatchHashArrayMapping[iBinarySearch];
            if (s != -1 && !isSetFlag(s, iArr) && (fieldDeserializer = this.sortedFieldDeserializers[s]) != null) {
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                if ((fieldInfo.parserFeatures & Feature.DisableFieldSmartMatch.mask) != 0) {
                    return null;
                }
                Class<?> cls = fieldInfo.fieldClass;
                if (zStartsWith && cls != Boolean.TYPE && cls != Boolean.class) {
                    return null;
                }
            }
        }
        return fieldDeserializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object createInstance(DefaultJSONParser defaultJSONParser, Type type) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        if ((type instanceof Class) && this.clazz.isInterface()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{type}, new JSONObject());
        }
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        Constructor<?> constructor = javaBeanInfo.defaultConstructor;
        Object obj = null;
        if (constructor == null && javaBeanInfo.factoryMethod == null) {
            return null;
        }
        Method method = javaBeanInfo.factoryMethod;
        if (method != null && javaBeanInfo.defaultConstructorParameterSize > 0) {
            return null;
        }
        try {
            if (javaBeanInfo.defaultConstructorParameterSize == 0) {
                if (constructor != null) {
                    objNewInstance = constructor.newInstance(new Object[0]);
                } else {
                    objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
                }
            } else {
                ParseContext context = defaultJSONParser.getContext();
                if (context != null && context.object != null) {
                    if (type instanceof Class) {
                        String name = ((Class) type).getName();
                        String strSubstring = name.substring(0, name.lastIndexOf(36));
                        Object obj2 = context.object;
                        String name2 = obj2.getClass().getName();
                        if (!name2.equals(strSubstring)) {
                            ParseContext parseContext = context.parent;
                            if (parseContext != null && parseContext.object != null && ("java.util.ArrayList".equals(name2) || "java.util.List".equals(name2) || "java.util.Collection".equals(name2) || "java.util.Map".equals(name2) || "java.util.HashMap".equals(name2))) {
                                if (parseContext.object.getClass().getName().equals(strSubstring)) {
                                    obj = parseContext.object;
                                }
                            } else {
                                obj = obj2;
                            }
                            obj2 = obj;
                        }
                        if (obj2 != null && (!(obj2 instanceof Collection) || !((Collection) obj2).isEmpty())) {
                            objNewInstance = constructor.newInstance(obj2);
                        } else {
                            throw new JSONException("can't create non-static inner class instance.");
                        }
                    } else {
                        throw new JSONException("can't create non-static inner class instance.");
                    }
                } else {
                    throw new JSONException("can't create non-static inner class instance.");
                }
            }
            if (defaultJSONParser != null && defaultJSONParser.lexer.isEnabled(Feature.InitStringFieldAsEmpty)) {
                for (FieldInfo fieldInfo : this.beanInfo.fields) {
                    if (fieldInfo.fieldClass == String.class) {
                        try {
                            fieldInfo.set(objNewInstance, "");
                        } catch (Exception e) {
                            throw new JSONException("create instance error, class ".concat(this.clazz.getName()), e);
                        }
                    }
                }
            }
            return objNewInstance;
        } catch (JSONException e2) {
            throw e2;
        } catch (Exception e3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create instance error, class ");
            sb.append(this.clazz.getName());
            throw new JSONException(StringBuilderCache.release(sb), e3);
        }
    }

    public Object createInstance(Map<String, Object> map, ParserConfig parserConfig) throws IllegalAccessException, InstantiationException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        Constructor<?> constructor;
        FieldInfo[] fieldInfoArr;
        FieldInfo[] fieldInfoArr2;
        Integer num;
        Object objCast;
        float f;
        double d;
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        boolean z = true;
        Object objNewInstance = null;
        if (javaBeanInfo.creatorConstructor == null && javaBeanInfo.factoryMethod == null) {
            Object objCreateInstance = createInstance((DefaultJSONParser) null, this.clazz);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                FieldDeserializer fieldDeserializerSmartMatch = smartMatch(key);
                if (fieldDeserializerSmartMatch != null) {
                    FieldInfo fieldInfo = fieldDeserializerSmartMatch.fieldInfo;
                    Field field = fieldInfo.field;
                    Type type = fieldInfo.fieldType;
                    if (field != null) {
                        Class<?> type2 = field.getType();
                        if (type2 == Boolean.TYPE) {
                            if (value == Boolean.FALSE) {
                                field.setBoolean(objCreateInstance, false);
                            } else if (value == Boolean.TRUE) {
                                field.setBoolean(objCreateInstance, true);
                            }
                        } else if (type2 == Integer.TYPE) {
                            if (value instanceof Number) {
                                field.setInt(objCreateInstance, ((Number) value).intValue());
                            }
                        } else if (type2 == Long.TYPE) {
                            if (value instanceof Number) {
                                field.setLong(objCreateInstance, ((Number) value).longValue());
                            }
                        } else if (type2 == Float.TYPE) {
                            if (value instanceof Number) {
                                field.setFloat(objCreateInstance, ((Number) value).floatValue());
                            } else if (value instanceof String) {
                                String str = (String) value;
                                if (str.length() <= 10) {
                                    f = TypeUtils.parseFloat(str);
                                } else {
                                    f = Float.parseFloat(str);
                                }
                                field.setFloat(objCreateInstance, f);
                            }
                        } else if (type2 == Double.TYPE) {
                            if (value instanceof Number) {
                                field.setDouble(objCreateInstance, ((Number) value).doubleValue());
                            } else if (value instanceof String) {
                                String str2 = (String) value;
                                if (str2.length() <= 10) {
                                    d = TypeUtils.parseDouble(str2);
                                } else {
                                    d = Double.parseDouble(str2);
                                }
                                field.setDouble(objCreateInstance, d);
                            }
                        } else if (value != null && type == value.getClass()) {
                            field.set(objCreateInstance, value);
                        }
                    }
                    String str3 = fieldInfo.format;
                    if (str3 != null && type == Date.class) {
                        objCast = TypeUtils.castToDate(value, str3);
                    } else if (type instanceof ParameterizedType) {
                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                    } else {
                        objCast = TypeUtils.cast(value, type, parserConfig);
                    }
                    fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                }
            }
            Method method = this.beanInfo.buildMethod;
            if (method != null) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, objCreateInstance, new Object[0]);
                } catch (Exception e) {
                    throw new JSONException("build object error", e);
                }
            }
            return objCreateInstance;
        }
        FieldInfo[] fieldInfoArr3 = javaBeanInfo.fields;
        int length = fieldInfoArr3.length;
        Object[] objArr = new Object[length];
        HashMap map2 = null;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo2 = fieldInfoArr3[i];
            Object objValueOf = map.get(fieldInfo2.name);
            if (objValueOf == null) {
                Class<?> cls = fieldInfo2.fieldClass;
                if (cls == Integer.TYPE) {
                    objValueOf = 0;
                } else if (cls == Long.TYPE) {
                    objValueOf = 0L;
                } else if (cls == Short.TYPE) {
                    objValueOf = (short) 0;
                } else if (cls == Byte.TYPE) {
                    objValueOf = (byte) 0;
                } else if (cls == Float.TYPE) {
                    objValueOf = Float.valueOf(0.0f);
                } else if (cls == Double.TYPE) {
                    objValueOf = Double.valueOf(0.0d);
                } else if (cls == Character.TYPE) {
                    objValueOf = '0';
                } else if (cls == Boolean.TYPE) {
                    objValueOf = Boolean.FALSE;
                }
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(fieldInfo2.name, Integer.valueOf(i));
            }
            objArr[i] = objValueOf;
        }
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                String key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                FieldDeserializer fieldDeserializerSmartMatch2 = smartMatch(key2);
                if (fieldDeserializerSmartMatch2 != null && (num = (Integer) map2.get(fieldDeserializerSmartMatch2.fieldInfo.name)) != null) {
                    objArr[num.intValue()] = value2;
                }
            }
        }
        JavaBeanInfo javaBeanInfo2 = this.beanInfo;
        if (javaBeanInfo2.creatorConstructor != null) {
            if (javaBeanInfo2.f5133kotlin) {
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (objArr[i2] == null && (fieldInfoArr2 = this.beanInfo.fields) != null && i2 < fieldInfoArr2.length) {
                        if (fieldInfoArr2[i2].fieldClass != String.class) {
                            break;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                if (!z && (constructor = this.beanInfo.kotlinDefaultConstructor) != null) {
                    try {
                        objNewInstance = constructor.newInstance(new Object[0]);
                        for (int i3 = 0; i3 < length; i3++) {
                            Object obj = objArr[i3];
                            if (obj != null && (fieldInfoArr = this.beanInfo.fields) != null && i3 < fieldInfoArr.length) {
                                fieldInfoArr[i3].set(objNewInstance, obj);
                            }
                        }
                    } catch (Exception e2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("create instance error, ");
                        sb.append(this.beanInfo.creatorConstructor.toGenericString());
                        throw new JSONException(StringBuilderCache.release(sb), e2);
                    }
                } else {
                    try {
                        return this.beanInfo.creatorConstructor.newInstance(objArr);
                    } catch (Exception e3) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("create instance error, ");
                        sb2.append(this.beanInfo.creatorConstructor.toGenericString());
                        throw new JSONException(StringBuilderCache.release(sb2), e3);
                    }
                }
            } else {
                z = false;
                if (!z) {
                }
                return this.beanInfo.creatorConstructor.newInstance(objArr);
            }
        } else {
            Method method2 = javaBeanInfo2.factoryMethod;
            if (method2 != null) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, objArr);
                } catch (Exception e4) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("create factory method error, ");
                    sb3.append(this.beanInfo.factoryMethod.toString());
                    throw new JSONException(StringBuilderCache.release(sb3), e4);
                }
            }
        }
        return objNewInstance;
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, 0);
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, JavaBeanInfo.build(cls, type, parserConfig.propertyNamingStrategy, parserConfig.fieldBased, parserConfig.compatibleWithJavaBean, parserConfig.isJacksonCompatible()));
    }

    public JavaBeanDeserializer getSeeAlso(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, String str) {
        JSONType jSONType = javaBeanInfo.jsonType;
        if (jSONType == null) {
            return null;
        }
        for (Class<?> cls : jSONType.seeAlso()) {
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            if (deserializer instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
                JavaBeanInfo javaBeanInfo2 = javaBeanDeserializer.beanInfo;
                if (javaBeanInfo2.typeName.equals(str)) {
                    return javaBeanDeserializer;
                }
                JavaBeanDeserializer seeAlso = getSeeAlso(parserConfig, javaBeanInfo2, str);
                if (seeAlso != null) {
                    return seeAlso;
                }
            }
        }
        return null;
    }

    public Enum scanEnum(JSONLexerBase jSONLexerBase, char[] cArr, ObjectDeserializer objectDeserializer) {
        EnumDeserializer enumDeserializer;
        if ((objectDeserializer instanceof EnumDeserializer) && (enumDeserializer = (EnumDeserializer) objectDeserializer) != null) {
            long jScanEnumSymbol = jSONLexerBase.scanEnumSymbol(cArr);
            if (jSONLexerBase.matchStat <= 0) {
                return null;
            }
            Enum enumByHashCode = enumDeserializer.getEnumByHashCode(jScanEnumSymbol);
            if (enumByHashCode == null) {
                if (jScanEnumSymbol == -3750763034362895579L) {
                    return null;
                }
                if (jSONLexerBase.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not match enum value, ");
                    sb.append(enumDeserializer.enumClass);
                    throw new JSONException(StringBuilderCache.release(sb));
                }
            }
            return enumByHashCode;
        }
        jSONLexerBase.matchStat = -1;
        return null;
    }

    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, int i) {
        return (T) deserialze(defaultJSONParser, type, obj, null, i, null);
    }

    public <T> T deserialzeArrayMapping(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2) {
        char c;
        Enum<?> enumScanEnum;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() == 14) {
            T t2 = (T) createInstance(defaultJSONParser, type);
            int length = this.sortedFieldDeserializers.length;
            int i = 0;
            while (true) {
                int i2 = 16;
                if (i >= length) {
                    break;
                }
                if (i == length - 1) {
                    c = ']';
                } else {
                    c = ',';
                }
                FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i];
                Class<?> cls = fieldDeserializer.fieldInfo.fieldClass;
                if (cls == Integer.TYPE) {
                    fieldDeserializer.setValue((Object) t2, jSONLexer.scanInt(c));
                } else if (cls == String.class) {
                    fieldDeserializer.setValue((Object) t2, jSONLexer.scanString(c));
                } else if (cls == Long.TYPE) {
                    fieldDeserializer.setValue(t2, jSONLexer.scanLong(c));
                } else if (cls.isEnum()) {
                    char current = jSONLexer.getCurrent();
                    if (current != '\"' && current != 'n') {
                        if (current >= '0' && current <= '9') {
                            enumScanEnum = ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.getConfig())).valueOf(jSONLexer.scanInt(c));
                        } else {
                            enumScanEnum = scanEnum(jSONLexer, c);
                        }
                    } else {
                        enumScanEnum = jSONLexer.scanEnum(cls, defaultJSONParser.getSymbolTable(), c);
                    }
                    fieldDeserializer.setValue(t2, enumScanEnum);
                } else if (cls == Boolean.TYPE) {
                    fieldDeserializer.setValue(t2, jSONLexer.scanBoolean(c));
                } else if (cls == Float.TYPE) {
                    fieldDeserializer.setValue(t2, Float.valueOf(jSONLexer.scanFloat(c)));
                } else if (cls == Double.TYPE) {
                    fieldDeserializer.setValue(t2, Double.valueOf(jSONLexer.scanDouble(c)));
                } else if (cls == Date.class && jSONLexer.getCurrent() == '1') {
                    fieldDeserializer.setValue(t2, new Date(jSONLexer.scanLong(c)));
                } else if (cls == BigDecimal.class) {
                    fieldDeserializer.setValue(t2, jSONLexer.scanDecimal(c));
                } else {
                    jSONLexer.nextToken(14);
                    FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                    fieldDeserializer.setValue(t2, defaultJSONParser.parseObject(fieldInfo.fieldType, fieldInfo.name));
                    if (jSONLexer.token() == 15) {
                        break;
                    }
                    if (c == ']') {
                        i2 = 15;
                    }
                    check(jSONLexer, i2);
                }
                i++;
            }
            jSONLexer.nextToken(16);
            return t2;
        }
        throw new JSONException("error");
    }

    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) {
        return parseField(defaultJSONParser, str, obj, type, map, null);
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i) {
        return parseRest(defaultJSONParser, type, obj, obj2, i, new int[0]);
    }

    public static void parseArray(Collection collection, ObjectDeserializer objectDeserializer, DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        int i = jSONLexerBase.token();
        if (i == 8) {
            jSONLexerBase.nextToken(16);
            jSONLexerBase.token();
            return;
        }
        if (i != 14) {
            defaultJSONParser.throwException(i);
        }
        if (jSONLexerBase.getCurrent() == '[') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(14);
        } else {
            jSONLexerBase.nextToken(14);
        }
        if (jSONLexerBase.token() == 15) {
            jSONLexerBase.nextToken();
            return;
        }
        int i2 = 0;
        while (true) {
            collection.add(objectDeserializer.deserialze(defaultJSONParser, type, Integer.valueOf(i2)));
            i2++;
            if (jSONLexerBase.token() != 16) {
                break;
            }
            if (jSONLexerBase.getCurrent() == '[') {
                jSONLexerBase.next();
                jSONLexerBase.setToken(14);
            } else {
                jSONLexerBase.nextToken(14);
            }
        }
        int i3 = jSONLexerBase.token();
        if (i3 != 15) {
            defaultJSONParser.throwException(i3);
        }
        if (jSONLexerBase.getCurrent() == ',') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(16);
        } else {
            jSONLexerBase.nextToken(16);
        }
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) {
        return deserialze(defaultJSONParser, type, obj, obj2, i, iArr);
    }

    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map, int[] iArr) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        FieldDeserializer fieldDeserializer;
        ?? r16;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        int i = Feature.DisableFieldSmartMatch.mask;
        if (!jSONLexer.isEnabled(i) && (i & this.beanInfo.parserFeatures) == 0) {
            fieldDeserializer = smartMatch(str, iArr);
        } else {
            fieldDeserializer = getFieldDeserializer(str);
        }
        int i2 = Feature.SupportNonPublicField.mask;
        if (fieldDeserializer == null && (jSONLexer.isEnabled(i2) || (i2 & this.beanInfo.parserFeatures) != 0)) {
            if (this.extraFieldDeserializers == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> superclass = this.clazz; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    for (Field field : superclass.getDeclaredFields()) {
                        String name = field.getName();
                        if (getFieldDeserializer(name) == null) {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                concurrentHashMap.put(name, field);
                            }
                        }
                    }
                }
                this.extraFieldDeserializers = concurrentHashMap;
            }
            Object obj2 = this.extraFieldDeserializers.get(str);
            if (obj2 != null) {
                if (obj2 instanceof FieldDeserializer) {
                    fieldDeserializer = (FieldDeserializer) obj2;
                    r16 = 1;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    r16 = 1;
                    fieldDeserializer = new DefaultFieldDeserializer(defaultJSONParser.getConfig(), this.clazz, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0, 0));
                    this.extraFieldDeserializers.put(str, fieldDeserializer);
                }
            } else {
                r16 = 1;
            }
        } else {
            r16 = 1;
        }
        if (fieldDeserializer == null) {
            if (jSONLexer.isEnabled(Feature.IgnoreNotMatch)) {
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i4 >= fieldDeserializerArr.length) {
                        break;
                    }
                    FieldDeserializer fieldDeserializer2 = fieldDeserializerArr[i4];
                    FieldInfo fieldInfo = fieldDeserializer2.fieldInfo;
                    if (fieldInfo.unwrapped && (fieldDeserializer2 instanceof DefaultFieldDeserializer)) {
                        if (fieldInfo.field != null) {
                            DefaultFieldDeserializer defaultFieldDeserializer = (DefaultFieldDeserializer) fieldDeserializer2;
                            ObjectDeserializer fieldValueDeserilizer = defaultFieldDeserializer.getFieldValueDeserilizer(defaultJSONParser.getConfig());
                            if (fieldValueDeserilizer instanceof JavaBeanDeserializer) {
                                FieldDeserializer fieldDeserializer3 = ((JavaBeanDeserializer) fieldValueDeserilizer).getFieldDeserializer(str);
                                if (fieldDeserializer3 != null) {
                                    try {
                                        Object objCreateInstance = fieldInfo.field.get(obj);
                                        if (objCreateInstance == null) {
                                            objCreateInstance = ((JavaBeanDeserializer) fieldValueDeserilizer).createInstance(defaultJSONParser, fieldInfo.fieldType);
                                            fieldDeserializer2.setValue(obj, objCreateInstance);
                                        }
                                        jSONLexer.nextTokenWithColon(defaultFieldDeserializer.getFastMatchToken());
                                        fieldDeserializer3.parseField(defaultJSONParser, objCreateInstance, type, map);
                                        i3 = i4;
                                    } catch (Exception e) {
                                        throw new JSONException("parse unwrapped field error.", e);
                                    }
                                } else {
                                    continue;
                                }
                            } else if (fieldValueDeserilizer instanceof MapDeserializer) {
                                MapDeserializer mapDeserializer = (MapDeserializer) fieldValueDeserilizer;
                                try {
                                    Map<Object, Object> mapCreateMap = (Map) fieldInfo.field.get(obj);
                                    if (mapCreateMap == null) {
                                        mapCreateMap = mapDeserializer.createMap(fieldInfo.fieldType);
                                        fieldDeserializer2.setValue(obj, mapCreateMap);
                                    }
                                    jSONLexer.nextTokenWithColon();
                                    mapCreateMap.put(str, defaultJSONParser.parse(str));
                                    i3 = i4;
                                } catch (Exception e2) {
                                    throw new JSONException("parse unwrapped field error.", e2);
                                }
                            } else {
                                continue;
                            }
                        } else if (fieldInfo.method.getParameterTypes().length == 2) {
                            jSONLexer.nextTokenWithColon();
                            Object obj3 = defaultJSONParser.parse(str);
                            try {
                                Method method = fieldInfo.method;
                                Object[] objArr = new Object[2];
                                objArr[0] = str;
                                objArr[r16] = obj3;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
                                i3 = i4;
                            } catch (Exception e3) {
                                throw new JSONException("parse unwrapped field error.", e3);
                            }
                        } else {
                            continue;
                        }
                    }
                    i4++;
                }
                if (i3 != -1) {
                    if (iArr != null) {
                        int i5 = i3 / 32;
                        iArr[i5] = iArr[i5] | (r16 << (i3 % 32));
                    }
                    return r16;
                }
                defaultJSONParser.parseExtra(obj, str);
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setter not found, class ");
            sb.append(this.clazz.getName());
            sb.append(", property ");
            sb.append(str);
            throw new JSONException(StringBuilderCache.release(sb));
        }
        int i6 = 0;
        while (true) {
            FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
            if (i6 < fieldDeserializerArr2.length) {
                if (fieldDeserializerArr2[i6] == fieldDeserializer) {
                    if (i6 != -1 && iArr != null && str.startsWith("_") && isSetFlag(i6, iArr)) {
                        defaultJSONParser.parseExtra(obj, str);
                        return false;
                    }
                } else {
                    i6++;
                }
            } else {
                i6 = -1;
                break;
            }
        }
        jSONLexer.nextTokenWithColon(fieldDeserializer.getFastMatchToken());
        fieldDeserializer.parseField(defaultJSONParser, obj, type, map);
        if (iArr != null) {
            int i7 = i6 / 32;
            iArr[i7] = iArr[i7] | (r16 << (i6 % 32));
        }
        return r16;
    }
}
